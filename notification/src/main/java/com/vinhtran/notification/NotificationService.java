package com.vinhtran.notification;

import com.vinhtran.clients.notification.NotificationRequest;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class NotificationService {


    private final NotificationRepository notificationRepository ;

    public void send(NotificationRequest notificationRequest) {
           notificationRepository.save(
                   Notification.builder()
                           .toCustomerId(notificationRequest.toCustomerId())
                           .message(notificationRequest.message())
                           .sender("vinhtran")
                           .sentAt(LocalDateTime.now())
                           .toCustomerEmail(notificationRequest.toCustomerName())
                           .build()
           ) ;
    }
}
