package com.b2p.config;

import com.b2p.entity.*;
import com.b2p.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CompanyRepository companyRepository;
    private final BrandRepository brandRepository;
    private final OwnershipRepository ownershipRepository;
    private final ConfusionRepository confusionRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) {
        if (brandRepository.count() > 0) {
            return;
        }
        seedData();
        seedDemoUser();
    }

    private void seedDemoUser() {
        if (!userRepository.existsByEmail("demo@brand2parent.com")) {
            userRepository.save(User.builder()
                    .email("demo@brand2parent.com")
                    .password(passwordEncoder.encode("demo123"))
                    .fullName("Demo User")
                    .build());
        }
    }

    private void seedData() {
        Map<String, Company> companies = new HashMap<>();

        record CompanySeed(String name, boolean isPublic, String ticker, String exchange,
                           String country, String sector, String description, String website) {}

        CompanySeed[] companySeeds = {
            new CompanySeed("Meta Platforms", true, "META", "NASDAQ", "USA", "Technology",
                "Social media and technology conglomerate owning Facebook, Instagram, and WhatsApp.", "https://meta.com"),
            new CompanySeed("Parle Products", false, null, null, "India", "Food & Beverage",
                "Private Indian FMCG company known for biscuits, snacks, and confectionery including Parle-G and Melody.", "https://www.parleproducts.com"),
            new CompanySeed("Parle Industries", true, "PARLEIND", "BSE", "India", "Glass & Packaging",
                "Publicly listed glass and packaging company. Not the owner of Parle biscuits or Melody toffee.", null),
            new CompanySeed("Gujarat Cooperative Milk Marketing Federation", false, null, null, "India", "Dairy",
                "Cooperative federation marketing Amul dairy products. Not a publicly listed company.", "https://amul.com"),
            new CompanySeed("Apple Inc.", true, "AAPL", "NASDAQ", "USA", "Technology",
                "Technology company designing iPhone, Mac, iPad, Apple Watch, and services.", "https://apple.com"),
            new CompanySeed("Alphabet Inc.", true, "GOOGL", "NASDAQ", "USA", "Technology",
                "Parent company of Google, YouTube, Android, and cloud services.", "https://abc.xyz"),
            new CompanySeed("The Coca-Cola Company", true, "KO", "NYSE", "USA", "Beverages",
                "Global beverage company owning Coca-Cola, Sprite, Fanta, and many other brands.", "https://coca-colacompany.com"),
            new CompanySeed("PepsiCo", true, "PEP", "NASDAQ", "USA", "Food & Beverage",
                "Global food and beverage company owning Pepsi, Lay's, Gatorade, Quaker, and Tropicana.", "https://pepsico.com"),
            new CompanySeed("Unilever PLC", true, "UL", "NYSE", "UK/Netherlands", "Consumer Goods",
                "Consumer goods giant owning Dove, Lifebuoy, Surf Excel, Knorr, and Magnum.", "https://unilever.com"),
            new CompanySeed("Hindustan Unilever", true, "HINDUNILVR", "NSE", "India", "Consumer Goods",
                "Indian subsidiary of Unilever, listed on Indian exchanges.", "https://hul.co.in"),
            new CompanySeed("Nestlé S.A.", true, "NSRGY", "OTC", "Switzerland", "Food & Beverage",
                "Global food company owning KitKat, Nescafé, Maggi, and Purina.", "https://nestle.com"),
            new CompanySeed("Nestlé India", true, "NESTLEIND", "NSE", "India", "Food & Beverage",
                "Listed Indian subsidiary of Nestlé S.A.", "https://nestle.in"),
            new CompanySeed("Procter & Gamble", true, "PG", "NYSE", "USA", "Consumer Goods",
                "Consumer goods company owning Pampers, Gillette, Tide, and Oral-B.", "https://pg.com"),
            new CompanySeed("Tata Consumer Products", true, "TATACONSUM", "NSE", "India", "Consumer Goods",
                "Tata Group company owning Tata Tea, Tata Salt, and Tetley in India.", "https://tataconsumer.com"),
            new CompanySeed("ITC Limited", true, "ITC", "NSE", "India", "Conglomerate",
                "Indian conglomerate with brands like Aashirvaad, Sunfeast, Bingo, and Classmate.", "https://itcportal.com"),
            new CompanySeed("Microsoft Corporation", true, "MSFT", "NASDAQ", "USA", "Technology",
                "Technology company owning Windows, Office, Xbox, LinkedIn, and Azure.", "https://microsoft.com"),
            new CompanySeed("Nike Inc.", true, "NKE", "NYSE", "USA", "Apparel",
                "Athletic footwear and apparel company behind the Nike and Jordan brands.", "https://nike.com"),
            new CompanySeed("Starbucks Corporation", true, "SBUX", "NASDAQ", "USA", "Restaurants",
                "Global coffeehouse chain and brand.", "https://starbucks.com"),
            new CompanySeed("McDonald's Corporation", true, "MCD", "NYSE", "USA", "Restaurants",
                "Global fast-food restaurant chain.", "https://mcdonalds.com"),
            new CompanySeed("Tesla Inc.", true, "TSLA", "NASDAQ", "USA", "Automotive",
                "Electric vehicle and clean energy company.", "https://tesla.com"),
            new CompanySeed("Samsung Electronics", true, "005930.KS", "KRX", "South Korea", "Technology",
                "Electronics giant behind Galaxy smartphones, TVs, and semiconductors.", "https://samsung.com"),
            new CompanySeed("Sony Group Corporation", true, "SONY", "NYSE", "Japan", "Entertainment",
                "Entertainment and electronics company behind PlayStation, Sony Pictures, and audio products.", "https://sony.com"),
            new CompanySeed("Colgate-Palmolive", true, "CL", "NYSE", "USA", "Consumer Goods",
                "Consumer products company behind Colgate toothpaste and Palmolive soap.", "https://colgatepalmolive.com"),
            new CompanySeed("Britannia Industries", true, "BRITANNIA", "NSE", "India", "Food & Beverage",
                "Indian food company known for biscuits, dairy, and bakery products.", "https://britannia.co.in"),
            new CompanySeed("Mondelez International", true, "MDLZ", "NASDAQ", "USA", "Food & Beverage",
                "Snack food company owning Cadbury, Oreo, Toblerone, and Trident.", "https://mondelezinternational.com"),
        };

        for (CompanySeed s : companySeeds) {
            Company c = companyRepository.save(Company.builder()
                    .name(s.name())
                    .slug(slugify(s.name()))
                    .isPublic(s.isPublic())
                    .ticker(s.ticker())
                    .exchange(s.exchange())
                    .country(s.country())
                    .sector(s.sector())
                    .description(s.description())
                    .website(s.website())
                    .build());
            companies.put(s.name(), c);
        }

        record BrandSeed(String name, String category, String description, String aliases,
                         String owner, String relationship, String notes) {}

        BrandSeed[] brandSeeds = {
            new BrandSeed("Instagram", "Social Media", "Photo and video sharing social network.", "insta,ig",
                "Meta Platforms", "product", "Instagram is a product/platform owned by Meta, not a separate public company."),
            new BrandSeed("WhatsApp", "Messaging", "Cross-platform messaging and VoIP service.", "whatsapp messenger",
                "Meta Platforms", "product", "Acquired by Facebook (now Meta) in 2014."),
            new BrandSeed("Facebook", "Social Media", "Social networking platform.", "fb,meta facebook",
                "Meta Platforms", "product", "Core platform of Meta Platforms."),
            new BrandSeed("Melody", "Confectionery", "Popular toffee brand in India.", "melody toffee,parle melody",
                "Parle Products", "brand", "Owned by private company Parle Products, not Parle Industries."),
            new BrandSeed("Parle-G", "Biscuits", "Iconic glucose biscuit brand in India.", "parle g,parleg",
                "Parle Products", "brand", "Flagship biscuit brand of Parle Products."),
            new BrandSeed("Amul", "Dairy", "India's largest dairy brand covering milk, butter, cheese, and ice cream.",
                "amul milk,amul butter,amul cheese", "Gujarat Cooperative Milk Marketing Federation", "brand",
                "Amul is a cooperative brand, not publicly listed. You cannot buy Amul stock directly."),
            new BrandSeed("iPhone", "Smartphones", "Apple's flagship smartphone line.", "apple iphone,iphone",
                "Apple Inc.", "product", "Invest via Apple Inc. (AAPL)."),
            new BrandSeed("YouTube", "Video Platform", "Online video sharing and streaming platform.", "yt,youtube premium",
                "Alphabet Inc.", "product", "Acquired by Google in 2006. Invest via Alphabet (GOOGL)."),
            new BrandSeed("Google", "Search Engine", "World's dominant search engine and technology platform.",
                "google search,alphabet google", "Alphabet Inc.", "brand", "Google is a subsidiary of Alphabet Inc."),
            new BrandSeed("Coca-Cola", "Soft Drinks", "World's most recognized cola beverage.", "coke,coca cola",
                "The Coca-Cola Company", "brand", "Invest via KO on NYSE."),
            new BrandSeed("Sprite", "Soft Drinks", "Lemon-lime flavored soft drink.", "sprite soda",
                "The Coca-Cola Company", "brand", null),
            new BrandSeed("Pepsi", "Soft Drinks", "Major cola beverage brand.", "pepsi cola",
                "PepsiCo", "brand", "Invest via PEP on NASDAQ."),
            new BrandSeed("Lay's", "Snacks", "Popular potato chip brand worldwide.", "lays chips,lay's potato chips",
                "PepsiCo", "brand", null),
            new BrandSeed("Dove", "Personal Care", "Personal care brand for soap, shampoo, and skincare.",
                "dove soap,dove shampoo", "Unilever PLC", "brand",
                "In India, many Unilever brands are marketed by listed subsidiary Hindustan Unilever."),
            new BrandSeed("Surf Excel", "Household", "Popular laundry detergent in India.", "surf excel detergent",
                "Hindustan Unilever", "brand", "Marketed by HUL in India. Invest via HINDUNILVR on NSE."),
            new BrandSeed("Maggi", "Food", "Instant noodles and seasoning brand.", "maggi noodles,maggi masala",
                "Nestlé India", "brand", "In India, Maggi is owned by listed Nestlé India (NESTLEIND). Global parent is Nestlé S.A."),
            new BrandSeed("KitKat", "Confectionery", "Chocolate-covered wafer bar.", "kit kat,kitkat chocolate",
                "Nestlé S.A.", "brand", "Global brand of Nestlé. In India, marketed by Nestlé India."),
            new BrandSeed("Gillette", "Personal Care", "Razors and grooming products brand.", "gillette razors,gillette fusion",
                "Procter & Gamble", "brand", "Invest via PG on NYSE."),
            new BrandSeed("Tata Tea", "Beverages", "Leading tea brand in India.", "tata tea premium,tata gold",
                "Tata Consumer Products", "brand", "Invest via TATACONSUM on NSE."),
            new BrandSeed("Sunfeast", "Biscuits", "Biscuit and pasta brand in India.", "sunfeast biscuits,sunfeast yippee",
                "ITC Limited", "brand", "Invest via ITC on NSE."),
            new BrandSeed("Xbox", "Gaming", "Microsoft's gaming console and services brand.", "xbox series,xbox game pass",
                "Microsoft Corporation", "product", "Invest via MSFT on NASDAQ."),
            new BrandSeed("Nike", "Apparel", "Athletic footwear and sportswear brand.", "nike shoes,nike air",
                "Nike Inc.", "brand", "Invest via NKE on NYSE."),
            new BrandSeed("Starbucks", "Coffee", "Global coffeehouse brand.", "starbucks coffee",
                "Starbucks Corporation", "brand", "Invest via SBUX on NASDAQ."),
            new BrandSeed("McDonald's", "Fast Food", "Global fast-food restaurant brand.", "mcdonalds,mcd",
                "McDonald's Corporation", "brand", "Invest via MCD on NYSE."),
            new BrandSeed("Tesla", "Automotive", "Electric vehicle brand.", "tesla cars,tesla model 3,tesla model y",
                "Tesla Inc.", "brand", "Invest via TSLA on NASDAQ."),
            new BrandSeed("Galaxy", "Smartphones", "Samsung's flagship smartphone line.", "samsung galaxy,galaxy s24",
                "Samsung Electronics", "product", "Invest via Samsung Electronics on KRX (005930.KS)."),
            new BrandSeed("PlayStation", "Gaming", "Sony's gaming console brand.", "ps5,playstation 5,ps4",
                "Sony Group Corporation", "product", "Invest via SONY on NYSE."),
            new BrandSeed("Colgate", "Personal Care", "Toothpaste and oral care brand.", "colgate toothpaste,colgate dental",
                "Colgate-Palmolive", "brand", "Invest via CL on NYSE."),
            new BrandSeed("Good Day", "Biscuits", "Popular cookie/biscuit brand in India.", "britannia good day,goodday biscuits",
                "Britannia Industries", "brand", "Invest via BRITANNIA on NSE."),
            new BrandSeed("Cadbury", "Confectionery", "Chocolate and confectionery brand.", "cadbury dairy milk,cadbury chocolate",
                "Mondelez International", "brand", "Invest via MDLZ on NASDAQ."),
            new BrandSeed("Oreo", "Confectionery", "Sandwich cookie brand.", "oreo cookies,oreo biscuit",
                "Mondelez International", "brand", null),
        };

        Map<String, Brand> brands = new HashMap<>();
        for (BrandSeed s : brandSeeds) {
            Brand brand = brandRepository.save(Brand.builder()
                    .name(s.name())
                    .slug(slugify(s.name()))
                    .category(s.category())
                    .description(s.description())
                    .aliases(s.aliases())
                    .build());
            brands.put(s.name(), brand);
            ownershipRepository.save(Ownership.builder()
                    .brand(brand)
                    .company(companies.get(s.owner()))
                    .relationship(s.relationship())
                    .notes(s.notes())
                    .build());
        }

        record ConfusionSeed(String brand, String wrong, String reason) {}

        ConfusionSeed[] confusionSeeds = {
            new ConfusionSeed("Melody", "Parle Industries",
                "Melody toffee is made by Parle Products (private), not Parle Industries (listed glass company). The similar Parle name causes frequent confusion."),
            new ConfusionSeed("Parle-G", "Parle Industries",
                "Parle-G biscuits belong to Parle Products. Parle Industries is a different, publicly listed company in the glass industry."),
            new ConfusionSeed("Instagram", null,
                "Instagram is not a separate public company. There is no Instagram stock — invest in Meta Platforms (META) instead."),
            new ConfusionSeed("Amul", null,
                "Amul is owned by a dairy cooperative (GCMMF), not a publicly traded company. There is no Amul stock to purchase."),
            new ConfusionSeed("Dove", "Unilever PLC",
                "While Dove globally belongs to Unilever PLC, Indian investors typically access it through listed subsidiary Hindustan Unilever (HINDUNILVR) rather than UL on NYSE."),
            new ConfusionSeed("Maggi", "Nestlé S.A.",
                "In India, Maggi is marketed by Nestlé India (NESTLEIND on NSE), which is the relevant listed entity for Indian retail investors."),
        };

        for (ConfusionSeed s : confusionSeeds) {
            Brand brand = brands.get(s.brand);
            Company owner = ownershipRepository.findByBrandId(brand.getId()).getFirst().getCompany();
            confusionRepository.save(Confusion.builder()
                    .brand(brand)
                    .company(owner)
                    .wrongCompany(s.wrong() != null ? companies.get(s.wrong()) : null)
                    .reason(s.reason())
                    .build());
        }
    }

    private static String slugify(String input) {
        return input.toLowerCase()
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("(^-|-$)", "");
    }
}
