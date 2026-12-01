import java.io.InputStreamReader;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) throws Exception {
        System.setOut(new PrintStream(System.out, true, "UTF-8"));

        while (true) {
            System.out.println("\nЛАБОРАТОРНА РОБОТА №3");
            System.out.println("1 - Завдання 1 (варіант 7): тест, іспит, випускний іспит, випробування");
            System.out.println("2 - Завдання 2 (варіант 4): абстрактний клас Root (Linear, Square)");
            System.out.println("3 - Завдання 3 (варіант 10): інтерфейс Series (Linear, Exponential)");
            System.out.println("0 - Вихід");
            switch (Input.readInt("Ваш вибір: ", 0, 3)) {
                case 1: Task1.run(); break;
                case 2: Task2.run(); break;
                case 3: Task3.run(); break;
                default:
                    System.out.println("Завершення програми.");
                    return;
            }
        }
    }
}

class Input {
    private static final Scanner in =
            new Scanner(new InputStreamReader(System.in, StandardCharsets.UTF_8));

    public static String readLine(String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }

    public static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = Integer.parseInt(in.nextLine().trim());
                if (v >= min && v <= max) return v;
            } catch (NumberFormatException ignored) { }
            System.out.println("Введіть ціле число від " + min + " до " + max + ".");
        }
    }

    public static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(in.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException ignored) { }
            System.out.println("Введіть число (наприклад, 2.5 або 2,5).");
        }
    }
}

//ЗАВДАННЯ 1 — ВАРІАНТ 7 
class Task1 {
    public static void run() {
        int n = Input.readInt("Скільки об'єктів ввести: ", 1, 100);
        Trial[] items = new Trial[n];  

        for (int i = 0; i < n; i++) {
            System.out.println("\nОб'єкт №" + (i + 1));
            System.out.println("1 - Випробування, 2 - Тест, 3 - Іспит, 4 - Випускний іспит");
            int type = Input.readInt("Тип: ", 1, 4);

            String name = Input.readLine("Назва: ");
            String date = Input.readLine("Дата: ");
            if (type == 1) {
                items[i] = new Trial(name, date);
                continue;
            }
            String subject = Input.readLine("Предмет: ");
            int questions = Input.readInt("Кількість запитань: ", 1, 1000);
            int pass = Input.readInt("Прохідний бал: ", 0, 1000);
            if (type == 2) {
                items[i] = new Test(name, date, subject, questions, pass);
                continue;
            }
            String examiner = Input.readLine("Екзаменатор: ");
            String form = Input.readLine("Форма (усно/письмово): ");
            int duration = Input.readInt("Тривалість, хв: ", 1, 1000);
            if (type == 3) {
                items[i] = new Exam(name, date, subject, questions, pass, examiner, form, duration);
                continue;
            }
            String head = Input.readLine("Голова комісії: ");
            String specialty = Input.readLine("Спеціальність: ");
            int graduates = Input.readInt("Кількість випускників: ", 1, 10000);
            items[i] = new FinalExam(name, date, subject, questions, pass,
                    examiner, form, duration, head, specialty, graduates);
        }

        System.out.println("\n=== Введені дані ===");
        for (Trial t : items) {
            t.Show();   
        }
    }

    static class Trial {
        private String name;      
        private String date;     

        public Trial(String name, String date) {
            this.name = name;
            this.date = date;
        }

        public String getName() { return name; }
        public String getDate() { return date; }

        public void Show() {
            System.out.println("Випробування: " + name + ", дата: " + date);
        }
    }

    static class Test extends Trial {
        private String subject;     
        private int questions;      
        private int passScore;     

        public Test(String name, String date, String subject, int questions, int passScore) {
            super(name, date);
            this.subject = subject;
            this.questions = questions;
            this.passScore = passScore;
        }

        public String getSubject() { return subject; }
        public int getQuestions() { return questions; }
        public int getPassScore() { return passScore; }

        @Override
        public void Show() {
            System.out.println("Тест: " + getName() + ", дата: " + getDate()
                    + ", предмет: " + subject + ", запитань: " + questions
                    + ", прохідний бал: " + passScore);
        }
    }

    static class Exam extends Test {
        private String examiner;    
        private String form;        
        private int duration;       

        public Exam(String name, String date, String subject, int questions, int passScore,
                    String examiner, String form, int duration) {
            super(name, date, subject, questions, passScore);
            this.examiner = examiner;
            this.form = form;
            this.duration = duration;
        }

        public String getExaminer() { return examiner; }
        public String getForm() { return form; }
        public int getDuration() { return duration; }

        @Override
        public void Show() {
            System.out.println("Іспит: " + getName() + ", дата: " + getDate()
                    + ", предмет: " + getSubject() + ", запитань: " + getQuestions()
                    + ", прохідний бал: " + getPassScore()
                    + ", екзаменатор: " + examiner + ", форма: " + form
                    + ", тривалість: " + duration + " хв");
        }
    }

    static class FinalExam extends Exam {
        private String commissionHead;  
        private String specialty;       
        private int graduates;          

        public FinalExam(String name, String date, String subject, int questions, int passScore,
                         String examiner, String form, int duration,
                         String commissionHead, String specialty, int graduates) {
            super(name, date, subject, questions, passScore, examiner, form, duration);
            this.commissionHead = commissionHead;
            this.specialty = specialty;
            this.graduates = graduates;
        }

        public String getCommissionHead() { return commissionHead; }
        public String getSpecialty() { return specialty; }
        public int getGraduates() { return graduates; }

        @Override
        public void Show() {
            System.out.println("Випускний іспит: " + getName() + ", дата: " + getDate()
                    + ", предмет: " + getSubject() + ", запитань: " + getQuestions()
                    + ", прохідний бал: " + getPassScore()
                    + ", екзаменатор: " + getExaminer() + ", форма: " + getForm()
                    + ", тривалість: " + getDuration() + " хв"
                    + ", голова комісії: " + commissionHead
                    + ", спеціальність: " + specialty
                    + ", випускників: " + graduates);
        }
    }
}

// ЗАВДАННЯ 2 — ВАРІАНТ 4
class Task2 {
    public static void run() {
        int n = Input.readInt("Скільки рівнянь ввести: ", 1, 100);
        Root[] eq = new Root[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nРівняння №" + (i + 1));
            int type = Input.readInt("1 - лінійне (ax+b=0), 2 - квадратне (ax^2+bx+c=0): ", 1, 2);
            if (type == 1) {
                eq[i] = new Linear(Input.readDouble("a = "), Input.readDouble("b = "));
            } else {
                eq[i] = new Square(Input.readDouble("a = "), Input.readDouble("b = "), Input.readDouble("c = "));
            }
        }

        System.out.println("\n=== Результати ===");
        for (Root r : eq) {
            r.calculate();   
            r.print();
        }

        System.out.println("\n=== Перевірка toString() та equals() ===");
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                System.out.println("[" + (i + 1) + "] equals [" + (j + 1) + "]: " + eq[i].equals(eq[j]));
            }
        }
    }

    abstract static class Root {
        protected double[] roots = new double[0];
        protected String status = "не обчислено";

        public abstract void calculate();

        public abstract void print();

        public double[] getRoots() { return roots.clone(); }
        public String getStatus() { return status; }

        protected static String fmt(double v) {
            return String.format(java.util.Locale.US, "%.4f", v);
        }
    }

    static class Linear extends Root {
        private final double a, b;

        public Linear(double a, double b) {
            this.a = a;
            this.b = b;
        }

        @Override
        public void calculate() {
            if (a != 0) {
                roots = new double[]{-b / a};
                status = "один корінь";
            } else if (b == 0) {
                roots = new double[0];
                status = "безліч розв'язків (0 = 0)";
            } else {
                roots = new double[0];
                status = "розв'язків немає";
            }
        }

        @Override
        public void print() {
            System.out.print(this + " -> ");
            if (roots.length == 1) System.out.println("x = " + fmt(roots[0]));
            else System.out.println(status);
        }

        @Override
        public String toString() {
            return String.format(java.util.Locale.US, "Linear: %.2f*x %s %.2f = 0",
                    a, b < 0 ? "-" : "+", Math.abs(b));
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Linear)) return false;
            Linear other = (Linear) o;
            return Double.compare(a, other.a) == 0 && Double.compare(b, other.b) == 0;
        }

        @Override
        public int hashCode() { return Objects.hash(a, b); }
    }

    static class Square extends Root {
        private final double a, b, c;
        private double complexRe, complexIm;   

        public Square(double a, double b, double c) {
            this.a = a;
            this.b = b;
            this.c = c;
        }

        @Override
        public void calculate() {
            if (a == 0) {                       
                Linear l = new Linear(b, c);
                l.calculate();
                roots = l.getRoots();
                status = "a = 0, рівняння лінійне: " + l.getStatus();
                return;
            }
            double d = b * b - 4 * a * c;
            if (d > 0) {
                double s = Math.sqrt(d);
                roots = new double[]{(-b - s) / (2 * a), (-b + s) / (2 * a)};
                status = "два різні дійсні корені";
            } else if (d == 0) {
                roots = new double[]{-b / (2 * a)};
                status = "кратний корінь";
            } else {
                roots = new double[0];
                complexRe = -b / (2 * a);
                complexIm = Math.sqrt(-d) / (2 * Math.abs(a));
                status = "комплексні корені";
            }
        }

        @Override
        public void print() {
            System.out.print(this + " -> ");
            if (roots.length == 2) {
                System.out.println("x1 = " + fmt(roots[0]) + ", x2 = " + fmt(roots[1]));
            } else if (roots.length == 1) {
                System.out.println("x = " + fmt(roots[0]) + " (" + status + ")");
            } else if (a != 0) {
                System.out.println("x1 = " + fmt(complexRe) + " - " + fmt(complexIm) + "i, "
                        + "x2 = " + fmt(complexRe) + " + " + fmt(complexIm) + "i");
            } else {
                System.out.println(status);
            }
        }

        @Override
        public String toString() {
            return String.format(java.util.Locale.US, "Square: %.2f*x^2 %s %.2f*x %s %.2f = 0",
                    a, b < 0 ? "-" : "+", Math.abs(b), c < 0 ? "-" : "+", Math.abs(c));
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Square)) return false;
            Square other = (Square) o;
            return Double.compare(a, other.a) == 0 && Double.compare(b, other.b) == 0
                    && Double.compare(c, other.c) == 0;
        }

        @Override
        public int hashCode() { return Objects.hash(a, b, c); }
    }
}

// ЗАВДАННЯ 3 — ВАРІАНТ 10
class Task3 {
    public static void run() {
        int count = Input.readInt("Скільки прогресій ввести: ", 1, 100);
        Series[] list = new Series[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\nПрогресія №" + (i + 1));
            int type = Input.readInt("1 - арифметична, 2 - геометрична: ", 1, 2);
            if (type == 1) {
                list[i] = new Linear(Input.readDouble("Перший член a1 = "), Input.readDouble("Різниця d = "));
            } else {
                list[i] = new Exponential(Input.readDouble("Перший член b1 = "), Input.readDouble("Знаменник q = "));
            }
        }

        int n = Input.readInt("\nНомер члена n (він же кількість членів для суми): ", 1, 1000);

        System.out.println("\n=== Результати ===");
        for (int i = 0; i < count; i++) {
            Series s = list[i];  
            System.out.println("[" + (i + 1) + "] " + s);
            System.out.println(String.format(Locale.US, "    член №%d = %.4f", n, s.term(n)));
            System.out.println(String.format(Locale.US, "    сума перших %d членів = %.4f", n, s.sum(n)));
        }

        System.out.println("\n=== Перевірка equals() ===");
        for (int i = 0; i < count; i++) {
            for (int j = i + 1; j < count; j++) {
                System.out.println("[" + (i + 1) + "] equals [" + (j + 1) + "]: " + list[i].equals(list[j]));
            }
        }
    }

    interface Series {
        double term(int n);

        double sum(int n);
    }

    static class Linear implements Series {
        private final double first;   
        private final double step;   

        public Linear(double first, double step) {
            this.first = first;
            this.step = step;
        }

        @Override
        public double term(int n) {
            check(n);
            return first + (n - 1) * step;
        }

        @Override
        public double sum(int n) {
            check(n);
            return (2 * first + (n - 1) * step) * n / 2;
        }

        private static void check(int n) {
            if (n < 1) throw new IllegalArgumentException("n має бути не менше 1");
        }

        @Override
        public String toString() {
            return String.format(java.util.Locale.US,
                    "Linear (арифметична): a1 = %.2f, d = %.2f", first, step);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Linear)) return false;
            Linear other = (Linear) o;
            return Double.compare(first, other.first) == 0 && Double.compare(step, other.step) == 0;
        }

        @Override
        public int hashCode() { return Objects.hash(first, step); }
    }

    static class Exponential implements Series {
        private final double first;   
        private final double ratio;  

        public Exponential(double first, double ratio) {
            this.first = first;
            this.ratio = ratio;
        }

        @Override
        public double term(int n) {
            check(n);
            return first * Math.pow(ratio, n - 1);
        }

        @Override
        public double sum(int n) {
            check(n);
            if (ratio == 1) return first * n;
            return first * (Math.pow(ratio, n) - 1) / (ratio - 1);
        }

        private static void check(int n) {
            if (n < 1) throw new IllegalArgumentException("n має бути не менше 1");
        }

        @Override
        public String toString() {
            return String.format(java.util.Locale.US,
                    "Exponential (геометрична): b1 = %.2f, q = %.2f", first, ratio);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Exponential)) return false;
            Exponential other = (Exponential) o;
            return Double.compare(first, other.first) == 0 && Double.compare(ratio, other.ratio) == 0;
        }

        @Override
        public int hashCode() { return Objects.hash(first, ratio); }
    }
}
