package com.siakad.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

class NotificationServiceTest {

    private NotificationService notificationService;

    @BeforeEach
    void setUp() {
        notificationService = mock(NotificationService.class);
    }

    @Test
    void testSendEmail_CalledOnce() {
        String email = "muti@mail.com";
        String subject = "Pendaftaran Berhasil";
        String message = "Selamat, Muti berhasil mendaftar!";

        notificationService.sendEmail(email, subject, message);

        verify(notificationService, times(1))
                .sendEmail(email, subject, message);
    }

    @Test
    void testSendSMS_CalledOnce() {
        String phone = "08123456789";
        String message = "Kode verifikasi untuk Ara: 1234";

        notificationService.sendSMS(phone, message);

        verify(notificationService, times(1))
                .sendSMS(phone, message);
    }
}