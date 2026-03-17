package com.example.luxuryhotel.config;

import com.example.luxuryhotel.entity.Faq;
import com.example.luxuryhotel.entity.Room;
import com.example.luxuryhotel.entity.User;
import com.example.luxuryhotel.enums.Role;
import com.example.luxuryhotel.enums.RoomStatus;
import com.example.luxuryhotel.enums.RoomType;
import com.example.luxuryhotel.repository.FaqRepository;
import com.example.luxuryhotel.repository.RoomRepository;
import com.example.luxuryhotel.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;

@Configuration
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final FaqRepository faqRepository;



    @Override
    public void run(String... args) {
        if (roomRepository.count() == 0) {
            Room singleRoom = Room.builder()
                    .roomNumber("101")
                    .type(RoomType.SINGLE)
                    .status(RoomStatus.AVAILABLE)
                    .pricePerNight(new BigDecimal("150.00"))
                    .description("Elegant single room for solo travelers.")
                    .imageUrl("/images/room-1.jpg")
                    .build();

            Room doubleRoom = Room.builder()
                    .roomNumber("202")
                    .type(RoomType.DOUBLE)
                    .status(RoomStatus.AVAILABLE)
                    .pricePerNight(new BigDecimal("250.00"))
                    .description("Spacious double room for couples.")
                    .imageUrl("/images/room-2.jpg")
                    .build();

            Room deluxeSuite = Room.builder()
                    .roomNumber("303")
                    .type(RoomType.DELUXE)
                    .status(RoomStatus.AVAILABLE)
                    .pricePerNight(new BigDecimal("400.00"))
                    .description("Luxury suite with premium amenities.")
                    .imageUrl("/images/room-3.jpg")
                    .build();

            Room presidentialSuite = Room.builder()
                    .roomNumber("404")
                    .type(RoomType.PRESIDENTIAL_SUITE)
                    .status(RoomStatus.AVAILABLE)
                    .pricePerNight(new BigDecimal("800.00"))
                    .description("Ultimate luxury experience.")
                    .imageUrl("/images/room-4.jpg")
                    .build();

            roomRepository.save(singleRoom);
            roomRepository.save(doubleRoom);
            roomRepository.save(deluxeSuite);
            roomRepository.save(presidentialSuite);
        }

        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = User.builder()
                    .username("admin")
                    .email("admin@luxuryhotel.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role(Role.ADMIN)
                    .build();
            userRepository.save(admin);
        }
        if (faqRepository.count() == 0) {

            Faq faq1 = Faq.builder()
                    .questionKeyword("qiymət,qiymet,neçəyə,neceye,məbləğ,pul")
                    .answer("Standart otaqlarımız 100 AZN-dən, Lüks otaqlarımız 250 AZN-dən başlayır. Ətraflı məlumat üçün saytımızın 'Otaqlar' bölməsinə baxa bilərsiniz.")
                    .build();

            Faq faq2 = Faq.builder()
                    .questionKeyword("ünvan,unvan,yerləşir,yerlesir,harada,harda,koordinat,adres")
                    .answer("Otelimiz Bakı şəhəri, Nizami küçəsində yerləşir. Sizi gözləyirik!")
                    .build();

            Faq faq3 = Faq.builder()
                    .questionKeyword("hovuz,spa,fitness,idman,basseyn")
                    .answer("Bəli, otelimizdə 7/24 fəaliyyət göstərən qapalı/açıq hovuz və SPA mərkəzi mövcuddur.")
                    .build();

            Faq faq4 = Faq.builder()
                    .questionKeyword("salam,hi,hello,hey,sabahın xeyir,axsamin xeyir")
                    .answer("Salam! Luxury Hotel Baku-ya xoş gəlmisiniz. Sizə necə kömək edə bilərəm? (Məsələn: qiymətlər, ünvan, hovuz barədə soruşa bilərsiniz)")
                    .build();

            faqRepository.save(faq1);
            faqRepository.save(faq2);
            faqRepository.save(faq3);
            faqRepository.save(faq4);
        }

    }
}

