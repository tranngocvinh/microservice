package com.vinhtran.customers;


import com.vinhtran.clients.fraud.FraudCheckResponse;
import com.vinhtran.clients.fraud.FraudClient;
import com.vinhtran.clients.notification.NotificationClient;
import com.vinhtran.clients.notification.NotificationRequest;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final FraudClient fraudClient ;
    private final NotificationClient notificationClient ;

    public void registerCustomer(CustomerRegistrationRequest request) {
        Customer customer = Customer.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .build();
        //todo :check if email valid
        //todo: check if email not taken
        customerRepository.saveAndFlush(customer);
try {
    //todo: check if fraudster
    FraudCheckResponse fraudCheckResponse = fraudClient.isFraudster(customer.getId()) ;

    if(fraudCheckResponse.isFraudster()){
        throw new IllegalStateException("fraudster") ;
    }
}catch  (Exception e) {
            System.err.println("Error calling fraud service: " + e.getMessage());
            e.printStackTrace();
        }
        notificationClient.sendNotification(
                new NotificationRequest(
                        customer.getId(),
                        customer.getEmail(),
                        String.format("successfull")
                )
        );


    }


}
