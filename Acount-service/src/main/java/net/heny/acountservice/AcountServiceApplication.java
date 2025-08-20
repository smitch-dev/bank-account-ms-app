package net.heny.acountservice;

import net.heny.acountservice.clients.CustomerRestClient;
import net.heny.acountservice.entities.BankAccount;
import net.heny.acountservice.enums.AccountType;
import net.heny.acountservice.repository.BankAccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.UUID;

@SpringBootApplication
@EnableFeignClients
public class AcountServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AcountServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner commandLineRunner(BankAccountRepository accountRepository, CustomerRestClient customerRestClient){
        return args -> {

            BankAccount b1 = new BankAccount();
            b1.setAccountId(UUID.randomUUID().toString());
            b1.setBalance(15000);
            b1.setCurrency("XAF");
            b1.setCreatedAt(LocalDate.now());
            b1.setType(AccountType.SAVING_ACCOUNT);
            b1.setCustomerId(Long.valueOf(2));


            BankAccount b2 = new BankAccount();
            b2.setAccountId(UUID.randomUUID().toString());
            b2.setBalance(35000);
            b2.setCurrency("USD");
            b2.setCreatedAt(LocalDate.now().minusDays(10));
            b2.setType(AccountType.CURRENT_ACCOUNT);
            b2.setCustomerId(Long.valueOf(2));

            BankAccount bankAccount1 = BankAccount.builder()
                    .balance(120000)
                    .accountId(UUID.randomUUID().toString())
                    .createdAt(LocalDate.now())
                    .type(AccountType.CURRENT_ACCOUNT)
                    .customerId(Long.valueOf(1))
                    .build();

            BankAccount bankAccount2 = BankAccount.builder()
                    .balance(160000)
                    .accountId(UUID.randomUUID().toString())
                    .createdAt(LocalDate.now())
                    .type(AccountType.CURRENT_ACCOUNT)
                    .customerId(Long.valueOf(1))
                    .build();


            accountRepository.save(b1);
            accountRepository.save(b2);
            accountRepository.save(bankAccount1);
            accountRepository.save(bankAccount2);



            System.out.println("✅ Comptes enregistrés dans la base !");

        };
    }
}
