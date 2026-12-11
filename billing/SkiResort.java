package billing;

import model.SkiPass;
import service.NotificationService;
import service.impl.EmailNotification;
import service.impl.SmsNotification;

public class SkiResort {
    private static int totalPassesCount = 0;
    private static double totalRevenue = 0.0;

    private final NotificationService notificationService;

    // Внедрение зависимости через конструктор (Dependency Injection)
    public SkiResort(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void processPayment(SkiPass skiPass, String contact, double finalPrice) {
        if (skiPass == null || finalPrice < 0) {
            System.out.println("[Ошибка оплаты] Некорректные данные ски-пасса или суммы.");
            return;
        }

        // Проверка корректности контакта в зависимости от способа уведомления
        String validContact = validateContact(contact);
        if (validContact == null) {
            System.out.println("[Ошибка уведомления] Оплата для " + skiPass.getHolderName()
                    + " проведена, но отправка чека отменена из-за некорректного контакта: " + contact);
        }

        totalPassesCount++;
        totalRevenue += finalPrice;

        if (validContact != null) {
            String message = String.format("Оплата на сумму %.2f руб. прошла успешно. Ски-пасс: %s (тариф: %s).",
                    finalPrice, skiPass.getHolderName(), skiPass.getTariffType());
            notificationService.sendNotification(message, validContact);
        }
    }

    private String validateContact(String contact) {
        if (contact == null || contact.isBlank()) {
            return null;
        }
        String trimmed = contact.trim();

        if (notificationService instanceof EmailNotification) {
            if (trimmed.contains("@") && trimmed.contains(".")) {
                return trimmed;
            } else {
                System.out.println("[Предупреждение] Некорректный Email '" + trimmed + "' (отсутствует '@' или '.').");
                return null;
            }
        } else if (notificationService instanceof SmsNotification) {
            if ((trimmed.startsWith("+7") || trimmed.startsWith("8")) && trimmed.length() >= 11) {
                return trimmed;
            } else {
                System.out.println("[Предупреждение] Некорректный номер телефона '" + trimmed
                        + "' (должен начинаться с +7 или 8 и содержать от 11 символов).");
                return null;
            }
        }
        return trimmed;
    }

    public static int getTotalPassesCount() {
        return totalPassesCount;
    }

    public static double getTotalRevenue() {
        return totalRevenue;
    }

    public static void printGlobalStats() {
        System.out.println("\n==========================================");
        System.out.println("   ИТОГОВАЯ СТАТИСТИКА КУРОРТА (Ч.2)");
        System.out.println("==========================================");
        System.out.println("Всего продано ски-пассов: " + totalPassesCount);
        System.out.printf("Суммарная выручка:        %.2f руб.%n", totalRevenue);
        System.out.println("==========================================");
    }
}