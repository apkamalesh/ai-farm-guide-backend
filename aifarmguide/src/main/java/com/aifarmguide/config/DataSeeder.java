package com.aifarmguide.config;

import com.aifarmguide.model.MarketPrice;
import com.aifarmguide.model.News;
import com.aifarmguide.repository.MarketPriceRepository;
import com.aifarmguide.repository.NewsRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final MarketPriceRepository marketPriceRepository;
    private final NewsRepository newsRepository;

    public DataSeeder(MarketPriceRepository marketPriceRepository,
                      NewsRepository newsRepository) {
        this.marketPriceRepository = marketPriceRepository;
        this.newsRepository = newsRepository;
    }

    @Override
    public void run(String... args) {
        seedMarketPrices();
        seedNews();
    }

    private void seedMarketPrices() {
        if (marketPriceRepository.count() > 0) return;

        LocalDate today = LocalDate.now();

        List<MarketPrice> prices = List.of(
            // Vegetables
            MarketPrice.builder().category("Vegetables").productName("Tomato")
                .price(24.0).changePercent(8.0).unit("kg").priceDate(today).build(),
            MarketPrice.builder().category("Vegetables").productName("Onion")
                .price(32.0).changePercent(5.0).unit("kg").priceDate(today).build(),
            MarketPrice.builder().category("Vegetables").productName("Potato")
                .price(30.0).changePercent(-2.0).unit("kg").priceDate(today).build(),
            MarketPrice.builder().category("Vegetables").productName("Brinjal")
                .price(18.0).changePercent(3.0).unit("kg").priceDate(today).build(),
            MarketPrice.builder().category("Vegetables").productName("Carrot")
                .price(40.0).changePercent(6.0).unit("kg").priceDate(today).build(),
            MarketPrice.builder().category("Vegetables").productName("Cauliflower")
                .price(25.0).changePercent(-1.0).unit("kg").priceDate(today).build(),

            // Fruits
            MarketPrice.builder().category("Fruits").productName("Banana")
                .price(60.0).changePercent(4.0).unit("dozen").priceDate(today).build(),
            MarketPrice.builder().category("Fruits").productName("Apple")
                .price(180.0).changePercent(-3.0).unit("kg").priceDate(today).build(),
            MarketPrice.builder().category("Fruits").productName("Guava")
                .price(80.0).changePercent(6.0).unit("kg").priceDate(today).build(),
            MarketPrice.builder().category("Fruits").productName("Mango")
                .price(120.0).changePercent(10.0).unit("kg").priceDate(today).build(),
            MarketPrice.builder().category("Fruits").productName("Papaya")
                .price(35.0).changePercent(2.0).unit("kg").priceDate(today).build(),

            // Flowers
            MarketPrice.builder().category("Flowers").productName("Jasmine")
                .price(400.0).changePercent(12.0).unit("kg").priceDate(today).build(),
            MarketPrice.builder().category("Flowers").productName("Rose")
                .price(150.0).changePercent(-4.0).unit("100 stems").priceDate(today).build(),
            MarketPrice.builder().category("Flowers").productName("Marigold")
                .price(120.0).changePercent(3.0).unit("kg").priceDate(today).build(),
            MarketPrice.builder().category("Flowers").productName("Lotus")
                .price(200.0).changePercent(7.0).unit("100 stems").priceDate(today).build()
        );

        marketPriceRepository.saveAll(prices);
        System.out.println("✅ Market prices seeded: " + prices.size() + " entries");
    }

    private void seedNews() {
        if (newsRepository.count() > 0) return;

        LocalDateTime now = LocalDateTime.now();

        List<News> newsList = List.of(
            // English News
            News.builder()
                .title("Southwest Monsoon Expected Early This Year")
                .content("The India Meteorological Department (IMD) has predicted that the southwest monsoon will arrive in Kerala by May 28, about 4 days earlier than usual. Farmers across South India should prepare their fields for kharif sowing. Early monsoon arrival indicates a good rainfall season ahead, which will benefit rice, sugarcane, and cotton crops.")
                .category("WEATHER_AND_FARMING")
                .imageUrl("https://images.unsplash.com/photo-1500382017468-9049fed747ef?w=800")
                .publishedAt(now.minusDays(1))
                .language("en")
                .build(),

            News.builder()
                .title("Government Increases MSP for Kharif Crops 2025")
                .content("The Cabinet Committee on Economic Affairs (CCEA) has approved an increase in Minimum Support Price (MSP) for all 14 kharif crops. Paddy MSP has been raised to ₹2,300 per quintal, an increase of ₹143. Cotton (medium staple) MSP increased to ₹7,121 per quintal. This decision is expected to benefit over 10 crore farming families across the country.")
                .category("GOVERNMENT_POLICY")
                .imageUrl("https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?w=800")
                .publishedAt(now.minusDays(2))
                .language("en")
                .build(),

            News.builder()
                .title("Fall Armyworm Alert: Protect Your Maize Crops")
                .content("Agricultural departments across Maharashtra, Karnataka, and Tamil Nadu have issued alerts about Fall Armyworm (Spodoptera frugiperda) infestations in maize fields. Farmers are advised to scout fields regularly. Recommended control: apply Emamectin Benzoate 5% SG at 4g per 10 litres of water at first sign of infestation. Coragen (Chlorantraniliprole) is also effective. Contact your nearest KVK for free pesticide kit.")
                .category("PEST_CONTROL")
                .imageUrl("https://images.unsplash.com/photo-1416879595882-3373a0480b5b?w=800")
                .publishedAt(now.minusDays(3))
                .language("en")
                .build(),

            News.builder()
                .title("PM-KISAN 19th Installment Released")
                .content("Prime Minister Narendra Modi has released the 19th installment of PM-KISAN scheme, transferring ₹2,000 directly to over 9.5 crore farmer accounts. Farmers who have not yet completed e-KYC can visit their nearest Common Service Centre (CSC). The scheme provides ₹6,000 per year to eligible farmer families in three equal installments.")
                .category("GOVERNMENT_POLICY")
                .imageUrl("https://images.unsplash.com/photo-1569974507005-6dc61f97fb5c?w=800")
                .publishedAt(now.minusDays(4))
                .language("en")
                .build(),

            News.builder()
                .title("Drip Irrigation Subsidy Available in Tamil Nadu")
                .content("Tamil Nadu government is offering 50-75% subsidy on drip and sprinkler irrigation systems under the Pradhan Mantri Krishi Sinchayee Yojana (PMKSY). Small and marginal farmers can avail up to 75% subsidy. Apply at your nearest Agriculture Department office or through the official Tamil Nadu Agriculture Department portal. Last date for application is June 30, 2025.")
                .category("GOVERNMENT_POLICY")
                .imageUrl("https://images.unsplash.com/photo-1625246333195-78d9c38ad449?w=800")
                .publishedAt(now.minusDays(5))
                .language("en")
                .build(),

            // Tamil News
            News.builder()
                .title("தென்மேற்கு பருவமழை இந்த ஆண்டு முன்கூட்டியே வரும்")
                .content("இந்திய வானிலை ஆய்வு மையம் (IMD) தென்மேற்கு பருவமழை மே 28 அன்று கேரளாவை அடையும் என்று கணிக்கிறது, வழக்கமாக வருவதை விட 4 நாட்கள் முன்னதாக. தென் இந்திய விவசாயிகள் கரீஃப் பயிர் விதைப்பிற்கு தங்கள் வயல்களை தயார் செய்ய வேண்டும். நெல், கரும்பு மற்றும் பருத்தி பயிர்களுக்கு இது நல்ல செய்தி.")
                .category("WEATHER_AND_FARMING")
                .imageUrl("https://images.unsplash.com/photo-1500382017468-9049fed747ef?w=800")
                .publishedAt(now.minusDays(1))
                .language("ta")
                .build(),

            News.builder()
                .title("கரீஃப் பயிர்களுக்கான MSP அதிகரிப்பு")
                .content("மத்திய அரசு 14 கரீஃப் பயிர்களுக்கான குறைந்தபட்ச ஆதரவு விலையை (MSP) அதிகரித்துள்ளது. நெல் MSP குவிண்டாலுக்கு ₹2,300 ஆக உயர்த்தப்பட்டுள்ளது. இந்த முடிவு 10 கோடிக்கும் அதிகமான விவசாய குடும்பங்களுக்கு பயனளிக்கும் என எதிர்பார்க்கப்படுகிறது.")
                .category("GOVERNMENT_POLICY")
                .imageUrl("https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b?w=800")
                .publishedAt(now.minusDays(2))
                .language("ta")
                .build(),

            News.builder()
                .title("வீழ்ச்சி நூற்புழு எச்சரிக்கை: உங்கள் மக்காச்சோள பயிர்களை பாதுகாக்கவும்")
                .content("மகாராஷ்டிரா, கர்நாடகா மற்றும் தமிழ்நாட்டில் மக்காச்சோள வயல்களில் வீழ்ச்சி நூற்புழு தாக்குதல் குறித்து விவசாய துறைகள் எச்சரிக்கை விடுத்துள்ளன. பரிந்துரைக்கப்பட்ட கட்டுப்பாடு: 10 லிட்டர் தண்ணீரில் 4 கிராம் Emamectin Benzoate 5% SG தெளிக்கவும்.")
                .category("PEST_CONTROL")
                .imageUrl("https://images.unsplash.com/photo-1416879595882-3373a0480b5b?w=800")
                .publishedAt(now.minusDays(3))
                .language("ta")
                .build()
        );

        newsRepository.saveAll(newsList);
        System.out.println("✅ News seeded: " + newsList.size() + " articles");
    }
}
