import billing.SkiResort;
import model.CorporateSkiPass;
import model.IndividualSkiPass;
import model.Instructor;
import model.SkiPass;
import service.impl.EmailNotification;
import service.impl.SmsNotification;

public class Main {
    public static void main(String[] args) {
        Instructor proInstructor = new Instructor("Алексей Смирнов", 2500.0);

        // 1. Сервис учета с SMS-уведомлениями для физ. лица
        SkiResort smsResort = new SkiResort(new SmsNotification());
        SkiPass userPass = new IndividualSkiPass("Иван Петров", 3000.0, "3 дня");
        double userPrice = userPass.calculateBillingPrice(proInstructor, 2); // 3000 * 2.4 + 2500 * 2 = 12200.0
        smsResort.processPayment(userPass, "+79991234567", userPrice);

        System.out.println();

        // 2. Сервис учета с Email-уведомлениями для корпоративного клиента (5 ски-пассов)
        SkiResort emailResort = new SkiResort(new EmailNotification());
        SkiPass corpPass = new CorporateSkiPass("ООО «ТехноСпорт»", 3000.0, "Утренний тариф", 5);
        // Попытка добавить инструктора корпоративному клиенту (выдаст предупреждение)
        double corpPrice = corpPass.calculateBillingPrice(proInstructor); // (3000 * 0.8) * 5 = 12000.0
        emailResort.processPayment(corpPass, "hr@technosport.ru", corpPrice);

        System.out.println();

        // 3. Демонстрация срабатывания проверок (некорректная цена, лицензии, тариф и телефон)
        SkiPass invalidPass = new CorporateSkiPass("ИП Тест", -50.0, "Ночной VIP", 0);
        double fallbackPrice = invalidPass.calculateBillingPrice(); // 100.0 * 1.0 * 1 = 100.0
        smsResort.processPayment(invalidPass, "12345", fallbackPrice);

        // 4. Вывод глобальной статистики
        SkiResort.printGlobalStats();
    }
}