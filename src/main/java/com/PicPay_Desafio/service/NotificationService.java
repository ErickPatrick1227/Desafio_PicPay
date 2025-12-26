package com.PicPay_Desafio.service;

import com.PicPay_Desafio.client.NotificationClient;
import com.PicPay_Desafio.entity.Transfer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private final NotificationClient notificationClient;
    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);

    public NotificationService(NotificationClient notificationClient) {
        this.notificationClient = notificationClient;
    }

    public void sendNotification(Transfer transfer) {
        try {
            logger.info("Sending notification for transfer...");
           var resp = notificationClient.sendNotification(transfer);

           if(resp.getStatusCode().isError()){
               logger.error("Error while sending notification, status code is not ok");
           }

        } catch (Exception e) {
            logger.error("Error while sending notification", e);
        }
    }
}
