import java.math.BigDecimal;
import java.math.RoundingMode;

public class IfElseStatementTheme {
    public static void main (String[] args) {
        System.out.println("1. ПЕРЕВОД ПСЕВДОКОДА НА ЯЗЫК JAVA");
        System.out.println();

        boolean isMale = true;
        int age = 18;
        double height = 1.8;

        if (!isMale) {
            System.out.println("Пол женский (isMale = " + isMale + ")");
        } else {
            System.out.println("Пол мужской (isMale = " + isMale + ")");
        }

        if (age >= 18) {
            System.out.println("Возраст: " + age + " - совершеннолетний");
        } else {
            System.out.println("Возраст: " + age + " - несовершеннолетний");
        }

        if (height < 1.8) {
            System.out.println("Рост: " + height + " м - ниже 1.8 м");
        } else {
            System.out.println("Рост: " + height + " м - выше 1.8 м");
        }
        System.out.println();
        System.out.println("2. ПОИСК БОЛЬШЕГО ЧИСЛА ШАГОВ");
        System.out.println();

        int stepsYesterday = 9437;
        int stepsToday = 11150;

        System.out.println("Кол-во шагов вчера: " + stepsYesterday);
        System.out.println("Кол-во шагов сегодня: " + stepsToday);

        if (stepsToday > stepsYesterday) {
            System.out.println("Кол-во шагов сегодня больше");
        } else if (stepsToday < stepsYesterday) {
            System.out.println("Кол-во шагов вчера больше");
        } else {
            System.out.println("Кол-во шагов одинаковое");
        }

        double avgSteps = (stepsToday + stepsYesterday) / 2.0;
        System.out.println("Среднее кол-во шагов: " + avgSteps);

        System.out.println();
        System.out.println("3. ПРОВЕРКА КОЛИЧЕСТВА ГОСТЕЙ");
        System.out.println();

        int guestCount = 19;

        if (guestCount < 0) {
            System.out.println("Кол-во гостей не может быть отрицательным");
        } else if (guestCount == 0) {
            System.out.println("Пока никто не записался на мероприятие!");
        } else if (guestCount % 2 == 0) {
            System.out.println("Записалось " + guestCount + " гостей. Можно формировать пары для конкурсов.");
        } else {
            System.out.println("Записалось " + guestCount + " гостей. Нужны индивидуальные задания.");
        }
        System.out.println();
        System.out.println("4.1 ОПРЕДЕЛЕНИЕ ПЕРВОГО СИМВОЛА НИКНЕЙМА");
        System.out.println();

        String nickName = "lucky";
        char firstChar = nickName.charAt(0);
        String charType;

        if (firstChar >= 'a' && firstChar <= 'z') {
            charType = "маленькой буквы";
        } else if (firstChar >= 'A' && firstChar <= 'Z') {
            charType = "большой буквы";
        } else if (firstChar >= '0' && firstChar <= '9') {
            charType = "цифры";
        } else {
            charType = "символа";
        }
        System.out.println("Имя " + nickName + " начинается c " + charType + " " + firstChar);

        System.out.println();
        System.out.println("4.2 ОПРЕДЕЛЕНИЕ ПЕРВОГО СИМВОЛА НИКНЕЙМА");
        System.out.println();

        String nickName2 = "Lucky";
        char firstChar2 = nickName2.charAt(0);
        String charType2;

        if (Character.isLowerCase(firstChar2)) {
            charType2 = "маленькой буквы";
        } else  if (Character.isUpperCase(firstChar2)) {
            charType2 = "большой буквы";
        } else if (Character.isDigit(firstChar2)) {
            charType2 = "цифры";
        } else {
            charType2 = "символа";
        }
        System.out.println("Имя " + nickName2 + " начинается c " + charType2 + " " + firstChar2);

        System.out.println();
        System.out.println("5. ИНВЕНТАРИЗАЦИЯ");
        System.out.println();

        int dbSerialNumber = 123; // серийный номер из условной базы данных
        int deviceSerialNumber = 555; // серийный номер на офисном компьютере

        int dbHundreds = dbSerialNumber / 100; // сотни
        int dbTens = (dbSerialNumber / 10) % 10; // десятки
        int dbOnes = dbSerialNumber % 10; // единицы

        int devHundreds = deviceSerialNumber / 100;
        int devTens = (deviceSerialNumber / 10) % 10;
        int devOnes = deviceSerialNumber % 10;

        if (dbSerialNumber == deviceSerialNumber) {
            System.out.println("[№" + dbSerialNumber + "]: компьютер на 3-м этаже в кабинете 2");
        } else {
            if (dbHundreds != devHundreds && dbTens != devTens && dbOnes != devOnes) {
                System.out.println("[№" + deviceSerialNumber + "]: оборудование не идентифицировано");
            } else {
                char h = (dbHundreds == devHundreds) ? (char) ('0' + devHundreds) : '_';
                char t = (dbTens == devTens) ? (char) ('0' + devTens) : '_';
                char o = (dbOnes == devOnes) ? (char) ('0' + devOnes) : '_';

                String message =
                """
                Нет полного совпадения:
                База данных: [№"""
                + dbSerialNumber + 
                """
                ]
                Фактический: [№"""
                + h + t + o +
                """
                ]
                """;
                System.out.println(message);
            }
        }
        System.out.println();
        System.out.println("6.1 ПОДСЧЕТ НАЧИСЛЕННЫХ БАНКОМ %");
        System.out.println();

        float depositAmount = 321123.79f;
        float percentRate;

        if (depositAmount < 100000) {
            percentRate = 0.05f;
        } else if (depositAmount <= 300000) {
            percentRate = 0.07f;
        } else {
            percentRate = 0.10f;
        }
        float interestaAmount = depositAmount * percentRate;
        float totalAmount = depositAmount + interestaAmount;

        System.out.println("Сумма вклада: " + depositAmount);
        System.out.println("Начисленные %: " + interestaAmount);
        System.out.println("Итоговая сумма: " + totalAmount);

        System.out.println();
        System.out.println("6.2 ПОДСЧЕТ НАЧИСЛЕННЫХ БАНКОМ %");
        System.out.println();

        BigDecimal depositAmountBd = new BigDecimal ("321123.79");
        BigDecimal percentRateBd;

        if (depositAmountBd.compareTo (new BigDecimal("100000")) < 0) {
            percentRateBd = new BigDecimal ("0.05");
        } else if (depositAmountBd.compareTo (new BigDecimal("300000")) <= 0) {
            percentRateBd = new BigDecimal ("0.07");
        } else {
            percentRateBd = new BigDecimal ("0.10");
        }
        BigDecimal interestaAmountBd = depositAmountBd.multiply(percentRateBd).setScale(2, RoundingMode.HALF_UP);
        BigDecimal totalAmountBd = depositAmountBd.add(interestaAmountBd);

        System.out.println("Сумма вклада: " + depositAmountBd);
        System.out.println("Начисленные %: " + interestaAmountBd);
        System.out.println("Итоговая сумма: " + totalAmountBd);

        System.out.println();
        System.out.println("7. ОПРЕДЕЛЕНИЕ ОЦЕНКИ ПО ПРЕДМЕТАМ");
        System.out.println();

        int historyPercent = 59;
        int programmingPercent = 92;

        int historyGrade;
        if (historyPercent <= 60) {
            historyGrade = 2;
        } else if (historyPercent <= 73) {
            historyGrade =3;
        } else if (historyPercent <= 91) {
            historyGrade = 4;
        } else {
            historyGrade = 5;
        }
        int programmingGrade;
        if (programmingPercent <= 60) {
            programmingGrade = 2;
        } else if (programmingPercent <= 73) {
            programmingGrade =3;
        } else if (programmingPercent <= 91) {
            programmingGrade = 4;
        } else {
            programmingGrade = 5;
        }
        System.out.println("История: " + historyGrade);
        System.out.println("Программирование: " + programmingGrade);

        System.out.println();
        System.out.println("8. РАСЧЕТ ГОДОВОЙ ПРИБЫЛИ");
        System.out.println();

        BigDecimal monthlySales = new BigDecimal ("13025.233");
        BigDecimal rentPerMonth = new BigDecimal ("5123.018");
        BigDecimal productionCost = new BigDecimal ("9001.729");

        BigDecimal monthlyProfit = 
                monthlySales
                        .subtract(rentPerMonth)
                        .subtract(productionCost);

        BigDecimal yearlyProfit =
                monthlyProfit.multiply(new BigDecimal("12"));
        yearlyProfit = yearlyProfit.setScale(2, RoundingMode.HALF_UP);

        String sign = "";
        if (yearlyProfit.compareTo(BigDecimal.ZERO) > 0) {
            sign = "+";
        }
        System.out.println("Прибыль за год: " + sign + yearlyProfit + " руб.");
    } 
}