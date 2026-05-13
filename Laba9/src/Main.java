import java.util.Scanner;

class Maim {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Info Student1 = new Info("", 0, "ул.Пушкина 24", "", 0, "Гриффиндор");
        Info Student2 = new Info("", 0, "ул.Мира 13", "", 0, "Пуффендуй");
        Info Student3 = new Info("", 0, "ул.Толстого 45", "", 0, "Пуффендуй");
        Info Student4 = new Info("", 0, "ул.Гоголя 5", "", 0, "Слизерин");

        Info ob[] = {Student1, Student2, Student3, Student4};
        for (Info inf : ob) {
            System.out.print("Введите ФИО: ");
            String s = scan.nextLine();
            inf.setFIO(s);
            System.out.println("ФИО:"+inf.getFIO());
            System.out.println("Введите год поступления: ");
            int y = scan.nextInt();
            inf.setDate(y);
            System.out.println("Адрес: " + inf.getAddress());
            System.out.println("Введите телефон: ");
            String n = scan.next();
            inf.setNumber(n);
            System.out.println("Номер:"+inf.getNumber());
            System.out.println("Введите курс: ");
            int w = scan.nextInt();
            System.out.println("Факу льтет: " + inf.getFaculty());
            scan.nextLine();
        }
        System.out.println("ФИО всех студентов:");
        for (Info inf : ob) {
            System.out.println(inf.getFIO());
        }
        System.out.print("Введите факультет: ");
        String faculty0 = scan.next();
        for (Info inf : ob) {
            if (inf.getFaculty().equals(faculty0)) {
                System.out.println(inf.getFIO());
            }
        }
        System.out.print("Введите год поступления: ");
        int year = scan.nextInt();
        for (Info inf : ob) {
            if (inf.getDate() > year) {
                System.out.println(inf.getFIO());
            }
        }
    }
}

class Info {
    private String FIO;
    private int date;
    private String Address;
    private String number;
    private int well;
    private String faculty;

    public Info(String FIO, int date, String Address, String number, int well, String faculty) {
        this.FIO = FIO;
        this.date = date;
        this.Address = Address;
        this.number = number;
        this.well = well;
        this.faculty = faculty;
    }

    public void setFIO(String FIO) {
        this.FIO = FIO;
    }

    public String getFIO() {
        return this.FIO;
    }
    public void setDate(int date) {
        this.date = date;
    }

    public int getDate() {
        return this.date;
    }

    public String getAddress() {
        return this.Address;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getNumber() {
        return this.number;
    }

    public void setWell(int well) {
        this.well = well;
    }

    public String getFaculty() {
        return this.faculty;
    }
}