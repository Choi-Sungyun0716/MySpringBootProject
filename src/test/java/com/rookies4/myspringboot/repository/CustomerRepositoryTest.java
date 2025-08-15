package com.rookies4.myspringboot.repository;

import com.rookies4.myspringboot.entity.Customer;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
//@Transactional
class CustomerRepositoryTest {
    @Autowired
    CustomerRepository customerRepository;

    @Test
    //@Rollback(value = false) //Rollback 처리하지 않음(데이터가 남아있음)
    void testUpdateCustomer(){
        Customer customer = customerRepository.findByCustomerId("AC001")
                .orElseThrow(()->new RuntimeException("Customer Not Found"));

        customer.setCustomerName("마이둘리2");
        customerRepository.save(customer);

    }
    @Test
    @Disabled
    void testNotFoundCustomer(){
        Customer notFoundCustomer = customerRepository.findByCustomerId("AC003")
                                    .orElseThrow(()->new RuntimeException("Customer Not Found"));

    }
    @Test
    @Disabled
    void testFindCustomer(){
        //findById() 호출
        Optional<Customer> customerById = customerRepository.findById(1L);
        assertThat(customerById).isNotEmpty();
        if(customerById.isPresent()){
            Customer existCustomer = customerById.get();
            assertThat(existCustomer.getId()).isEqualTo(1L);
        }

        Optional<Customer> customerByCustomerId = customerRepository.findByCustomerId("AC001");
        Customer ac001Cumstomer = customerByCustomerId.orElseGet(() -> new Customer());
        assertThat(ac001Cumstomer.getCustomerName()).isEqualTo("스프링부트");

        Customer notFoundCustomer = customerRepository.findByCustomerId("AC003").orElseGet(() -> new Customer());

        assertThat(notFoundCustomer.getCustomerName()).isNull();
    }

    @Test
    @Rollback(value = false) //Rollback 처리하지 않음(데이터가 남아있음)
    @Disabled
    //Customer 등록
    void testSaveCustomer(){
        //Given (준비단계)
        Customer customer= new Customer();
        customer.setCustomerId("AC002");
        customer.setCustomerName("스프링FW");

        //When (실행단계
        Customer savedCustomer = customerRepository.save(customer);


        //Then (검증단계)
        //assertEquals(expected, actual)
        //등록된 customer 엔티티객체가 NULL이 아닌지를 체크
        System.out.println(savedCustomer.getCustomerName());
        assertThat(savedCustomer).isNotNull();
        assertThat(savedCustomer.getCustomerName()).isEqualTo("스프링FW");

    }
}