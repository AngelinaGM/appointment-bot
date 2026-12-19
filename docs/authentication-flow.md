# Flow
Start page: https://appointment.blsspainrussia.ru/Global  
https://appointment.blsspainrussia.ru/Global/Account/LogIn

## Prerequisities
Appointment application form has been filled manually by the user

## Steps

1. IMPORTANT NOTICE popup with OK button

2. Input email and tick checkbox about personal data, Verify btn

3. Input password and CAPTCHA and click Submit

4. Click Book now

5. Сaptcha

5. Fill form click Submit (long request)
Page: Appointment slots are not available


### Flow from network recording 
|  |  | Endpoint | HTTP | Time |
|---:|---|---|---:|---:|
| 1 | POST | `/Global/account/LoginSubmit` | 302 | 119 ms |
| 2 | GET | `/Global/newcaptcha/logincaptcha` | 200 | 458 ms |
| 3 | POST | `/Global/NewCaptcha/LoginCaptchaSubmit` | 302 | 301 ms |
| 4 | GET | `/` | 200 | 105 ms |
| 5 | GET | `/Global/appointment/newappointment` | 302 | 182 ms |
| 6 | GET | `/Global/Appointment/VisaType` | 200 | 181 ms |
| 7 | POST | `/Global/Appointment/VisaType` | 302 | 227 ms |
| 8 | GET | `/Global/Appointment/AppointmentCaptcha` | 200 | 336 ms |
| 9 | POST | `/Global/appointment/appointmentcaptcha` | 302 | 168 ms |
| 10 | GET | `/Global/Appointment/SlotSelection` | 302 | **6146 ms** |
| 11 | GET | `/Global/Appointment/NewAppointment` | 200 | 140 ms |


### Cookies live

| Cookie | Expires / Max-Age  |~ left at 16:29 | conclusions|
|---|---|---:|---|
| `.AspNetCore.Cookies` | 19.12.2026 16:47:37 | 18 min 38 s | looks like an authorization cookie |
| `.AspNetCore.Antiforgery...` | Session |  | Antiforgery cookie |
| `qrator_jsid2` | 19.12.2026 16:43:43 | 14 min 43 s | Cookie QRATOR infrastracture |
| `qrator_jsr` | 19.12.2026 16:32:31 | 3 min 32 s | Cookie QRATOR infrastracture|
| `visitorId` | Session |  | user id  |


at 16:40 still logged in

(there was 504 respons for slots selection)

at 17:09 need to login