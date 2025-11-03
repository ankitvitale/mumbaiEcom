package com.mumbaiE_com.Service;

import com.mumbaiE_com.DTO.ProductDto.ProductRequest;
import com.mumbaiE_com.DTO.ProductDto.ProductResponseDto;
import com.mumbaiE_com.DTO.ProductDto.VariantRequest;
import com.mumbaiE_com.Entity.Banner;
import com.mumbaiE_com.Entity.Categories;
import com.mumbaiE_com.Entity.Product;
import com.mumbaiE_com.Entity.Variant;
import com.mumbaiE_com.Mapper.ProductMapper;
import com.mumbaiE_com.Repository.BannerRepository;
import com.mumbaiE_com.Repository.CategorieRepository;
import com.mumbaiE_com.Repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private ImageService imagesService;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private BannerRepository bannerRepository;

    @Autowired
    private CategorieRepository categorieRepository;
//    @Transactional
//    public Product addProduct(ProductRequest productRequest, List<MultipartFile> images) throws IOException {
//        Product product = productMapper.toEntity(productRequest);
//
//        List<VariantRequest> variantRequests = productRequest.getVariants();
//        if (variantRequests != null && !variantRequests.isEmpty()) {
//            for (int i = 0; i < variantRequests.size(); i++) {
//                Variant variant = productMapper.toEntity(variantRequests.get(i));
//                MultipartFile image = (images != null && i < images.size()) ? images.get(i) : null;
//
//                List<String> imageUrls = new ArrayList<>();
//                if (image != null) {
//                    String imageUrl = imagesService.uploadFileToSpace(image);
//                     imageUrls.add(imageUrl);
//                }
//
//                variant.setProduct(product);
//                product.getVariants().add(variant);
//            }
//        }
//
//        return productRepository.save(product);
//    }


    @Transactional
    public Product addProduct(ProductRequest productRequest, List<MultipartFile> images) throws IOException {
        Product product = productMapper.toEntity(productRequest);

        List<VariantRequest> variantRequests = productRequest.getVariants();
        if (variantRequests != null && !variantRequests.isEmpty()) {
            for (int i = 0; i < variantRequests.size(); i++) {
                Variant variant = productMapper.toEntity(variantRequests.get(i));

                List<String> imageUrls = new ArrayList<>();
                if (images != null && i < images.size()) {
                    String imageUrl = imagesService.uploadFileToSpace(images.get(i));
                    imageUrls.add(imageUrl);
                }

                variant.setImageUrls(imageUrls);
                variant.setProduct(product);
                product.getVariants().add(variant);
            }
        }

        return productRepository.save(product);
    }


public List<ProductResponseDto> getAllProducts() {
    return productRepository.findAll()
            .stream()
            .map(product -> {
                double discountPercentage = getDiscountForProductOrCategory(product.getId(), product.getCategory());

                ProductResponseDto dto = productMapper.toResponseDto(product);

                dto.getVariants().forEach(variantDto -> {
                    variantDto.setDiscountedPrice(
                            calculateDiscountedPrice(variantDto.getPrice(), discountPercentage)
                    );
                });

                return dto;
            })
            .toList();
}
    private double getDiscountForProductOrCategory(Long productId, String category) {
        // 1️⃣ Product-wise discount (highest priority)
        Optional<Banner> productBanner = bannerRepository.findByProductId(productId);
        if (productBanner.isPresent()) {
            return productBanner.get().getDiscount();
        }

        // 2️⃣ Category-wise discount
        Optional<Banner> categoryBanner = bannerRepository.findByCategoryIgnoreCase(category);
        if (categoryBanner.isPresent()) {
            return categoryBanner.get().getDiscount();
        }

        // 3️⃣ No discount
        return 0.0;
    }


    private double calculateDiscountedPrice(double price, double discountPercentage) {
        return price - (price * discountPercentage / 100);
    }


    public ProductResponseDto getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + id));

        double discountPercentage = getDiscountForProductOrCategory(product.getId(), product.getCategory());

        ProductResponseDto dto = productMapper.toResponseDto(product);

        dto.getVariants().forEach(variantDto -> {
            variantDto.setDiscountedPrice(
                    calculateDiscountedPrice(variantDto.getPrice(), discountPercentage)
            );
        });

        return dto;
    }

    @Transactional
    public Product editProduct(Long id, ProductRequest productRequest, List<MultipartFile> images) throws IOException {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id " + id));

        existingProduct.setName(productRequest.getName());
        existingProduct.setDescription(productRequest.getDescription());
        existingProduct.setCategory(productRequest.getCategory());
        existingProduct.setPickupLocation(productRequest.getPickupLocation());

        existingProduct.getVariants().clear();

        List<VariantRequest> variantRequests = productRequest.getVariants();
        if (variantRequests != null && !variantRequests.isEmpty()) {
            for (int i = 0; i < variantRequests.size(); i++) {
                Variant variant = productMapper.toEntity(variantRequests.get(i));
                MultipartFile image = (images != null && i < images.size()) ? images.get(i) : null;

                if (image != null) {
                    String imageUrl = imagesService.uploadFileToSpace(image);
                    variant.setImageUrls(Collections.singletonList(imageUrl));
                }

                variant.setProduct(existingProduct);
                existingProduct.getVariants().add(variant);
            }
        }

        return productRepository.save(existingProduct);
    }



    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found with id " + id);
        }
        productRepository.deleteById(id);
    }









//    public List<ProductResponseDto> getAllProducts() {
//        return productRepository.findAll()
//                .stream()
//                .map(product -> {
//                    double discountPercentage = getDiscountForCategory(product.getCategory());
//
//                    ProductResponseDto dto = productMapper.toResponseDto(product);
//
//                    dto.getVariants().forEach(variantDto -> {
//                        variantDto.setDiscountedPrice(
//                                calculateDiscountedPrice(variantDto.getPrice(), discountPercentage)
//                        );
//                    });
//
//                    return dto;
//                })
//                .toList();
//    }
//
//    private double getDiscountForCategory(String category) {
//        // 1. First check directly in Banner
//        Optional<Banner> bannerOpt = bannerRepository.findByCategoryIgnoreCase(category);
//        if (bannerOpt.isPresent()) {
//            return bannerOpt.get().getDiscount();
//        }
//
//        // 2. If not found, check Categories table
//        Optional<Categories> categoryOpt = categorieRepository.findByCategoryNameIgnoreCase(category);
//        if (categoryOpt.isPresent()) {
//            String categoryName = categoryOpt.get().getCategoryName();
//
//            // 3. Try again in Banner with categoryName
//            return bannerRepository.findByCategoryIgnoreCase(categoryName)
//                    .map(Banner::getDiscount)
//                    .orElse(0.0);
//        }
//
//        // 4. No discount
//        return 0.0;
//    }

}
