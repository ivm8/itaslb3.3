import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        Scanner scan = new Scanner(System.in);
        sozdanie a = new sozdanie();
        a.sozd();
        treug tre = new treug();
        preumtr tre1= new preumtr();
        fakt fa = new fakt();
        ploshad tre3 = new ploshad();
        chetnoe fa2 = new chetnoe();
        nechetnoe fa3 = new nechetnoe();
        zadanie zad1 = new zadanie();
        vivod viv1 = new vivod();
        zapolnenie a1 = new zapolnenie();
        otkritie a2 = new otkritie();
        tablica a3 = new tablica();
        excel a4 = new excel();
        while (true) {
            System.out.println("Выберите действие");
            System.out.println("1.Ввести числа");
            System.out.println("2.Вывести числа");
            System.out.println("3.Периметр и площадь треугольника");
            System.out.println("4.Чётный факториал");
            System.out.println("5.Нечётный факториал");
            System.out.println("6.Вывести числа в таблицу");
            System.out.println("7.Вывести таблицу в массив чисел");
            System.out.println("8.Вывод всех таблиц");
            System.out.println("9.Вывод данных в exel");
            System.out.println("0.Завершение работы");
            int vib = scan.nextInt();
            if (vib == 1) {
                zad1.zadan(tre,fa);
                tre1.prem(tre);
            }
            if (vib == 2) {
                viv1.viv(tre,fa);
            }
            if (vib == 3) {
                tre3.plosh(tre);
            }
            if (vib == 4) {
                fa2.chet(fa);
            }
            if (vib == 5) {
                fa3.nechet(fa);
            }
            if(vib==6){
                a1.zap(a,tre,fa);
            }
            if(vib ==0){
                break;
            }
            if(vib==7){
                a2.otkr(a,tre,fa);
            }
            if(vib==8){
                a3.tabli(a);
            }
            if(vib==9){
                a4.exel(a,tre,fa);
            }
        }
    }
}
class treug{
    int x;
    int y;
    int z;
    double S;
    int p;
    String type;
}
class preumtr extends treug{
    void prem(treug x1){
        int max = Math.max(x1.x,Math.max(x1.y,x1.z));
        int min = Math.min(x1.x,Math.min(x1.y,x1.z));
        int mid =x1.x+x1.y+x1.z-max-min;
        if (Math.pow(max,2)==Math.pow(mid,2)+Math.pow(min,2)){x1.type ="priamougol";}
        else{x1.type = "nepriamougol";}
    }
}
class fakt {
    static int a;
    long b;
    long c;
}
class zadanie extends treug{
    Scanner scan= new Scanner(System.in);
    void zadan(treug x1,fakt x2){
        System.out.println("Введите стороны треугольника");
        x1.x=scan.nextInt();
        x1.y=scan.nextInt();
        x1.z=scan.nextInt();
        System.out.println("Введите факториал");
        x2.a=scan.nextInt();
    }
}
class vivod extends treug{
    void viv(treug x1,fakt x2){
        System.out.println("A= "+x1.x);
        System.out.println("B= "+x1.y);
        System.out.println("C= "+x1.z);
        System.out.println(x1.type);
        System.out.println("p= "+x1.p);
        System.out.println("S= "+x1.S);
        System.out.println("X= "+x2.a);
        System.out.println("Чётный X!!= "+x2.b);
        System.out.println("Нечётный X!!= "+x2.c);
    }
}

class ploshad extends treug{
    void plosh(treug x1){
        x1.p = x1.x+x1.y+x1.z;
        double p2 = x1.p / 2.0;
        x1.S = Math.sqrt(p2 * (p2 - x1.x) * (p2 - x1.y) * (p2 - x1.z));
    }
}
class chetnoe extends fakt{
    void chet(fakt x1) {
        if (x1.a < 0) {
            throw new IllegalArgumentException("Число должно быть неотрицательным");
        }
        x1.b = 1;
        for (int i = 2; i <= x1.a; i += 2) {
            x1.b *= i;
        }
    }
}
class nechetnoe extends fakt{
    void nechet(fakt x1) {
        if (x1.a < 0) {
            throw new IllegalArgumentException("Число должно быть неотрицательным");
        }

        x1.c = 1;
        for (int i = 1; i <= x1.a; i += 2) {
            x1.c *= i;
        }
    }
}
class sozdanie extends  treug{
    Scanner scan = new Scanner(System.in);
    String tablename;
    Statement stat;
    Connection conn;
    void sozd() throws SQLException {
        Scanner scan = new Scanner(System.in);
        String postgresssqlurl = "jdbc:postgresql://localhost:5432/postgres";
        System.out.println("Введите название таблицы");
        tablename = scan.nextLine();
        try {
            conn = DriverManager.getConnection(postgresssqlurl, "postgres", "ae123");
            System.out.println("Подключение прошло успешно");
        } catch (SQLException e) {
            System.out.println("Не удалось подключится к базе данных");
            System.out.println(e);
        }
        if (conn == null) {
            System.out.println("Нет подключения к БД");
        }
        stat = conn.createStatement();
    }
}
class zapolnenie extends treug{
    void zap(sozdanie x1,treug x2,fakt x3)throws SQLException{
        String createTableSQL = "CREATE TABLE IF NOT EXISTS " + x1.tablename + " (" +
                "tt1 INT ," +
                "tt2 INT ," +
                "tt3 INT ," +
                "tt4 DOUBLE PRECISION," +
                "tt5 INT ," +
                "tt6 VARCHAR(50) ," +
                "tt7 INT ," +
                "tt8 BIGINT ," +
                "tt9 BIGINT )";
        x1.stat.executeUpdate(createTableSQL);
        System.out.println("Таблица '" + x1.tablename + "' создана");
        String clearTableSQL = "DELETE FROM " + x1.tablename;
        x1.stat.executeUpdate(clearTableSQL);
        String insertSQL = "INSERT INTO " + x1.tablename +
                " (tt1, tt2, tt3, tt4, tt5, tt6, tt7, tt8, tt9) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement pstmt = x1.conn.prepareStatement(insertSQL);
        int tt1 =x2.x;
        int tt2 =x2.y;
        int tt3 =x2.z;
        double tt4 = x2.S;
        int tt5 =x2.p;
        String tt6 =x2.type;
        int tt7 = x3.a;
        long tt8 =x3.b;
        long tt9 =x3.c;

        pstmt.setInt(1, tt1);
        pstmt.setInt(2, tt2);
        pstmt.setInt(3, tt3);
        pstmt.setDouble(4, tt4);
        pstmt.setInt(5, tt5);
        pstmt.setString(6, tt6);
        pstmt.setInt(7, tt7);
        pstmt.setLong(8, tt8);
        pstmt.setLong(9, tt9);
            pstmt.executeUpdate();


        System.out.println("\nТаблица заполнена 6 строками данных!");
        pstmt.close();
    }
}
class otkritie extends treug{
    void otkr(sozdanie x1, treug x2, fakt x3) throws SQLException {
        if (x1.stat == null) {
            throw new SQLException("Statement не инициализирован");
        }

        String selectSQL = "SELECT tt1, tt2, tt3, tt4, tt5, tt6, tt7, tt8, tt9 FROM " + x1.tablename;
        ResultSet rs = x1.stat.executeQuery(selectSQL);


        if (rs.next()) {
            x2.x = rs.getInt("tt1");
            x2.y = rs.getInt("tt2");
            x2.z = rs.getInt("tt3");
            x2.S = rs.getDouble("tt4");
            x2.p = rs.getInt("tt5");
            x2.type = rs.getString("tt6");
            x3.a = rs.getInt("tt7");
            x3.b = rs.getLong("tt8");
            x3.c = rs.getLong("tt9");

            System.out.println("Данные успешно загружены из таблицы");
        } else {
            System.out.println("В таблице нет данных");
        }

        rs.close();
    }
}
class tablica extends treug{
    void tabli(sozdanie x1) throws SQLException {
        if (x1.stat == null) {
            throw new SQLException("Statement не инициализирован");
        }

        String query = "SELECT table_name " +
                "FROM information_schema.tables " +
                "WHERE table_schema = 'public' " +
                "AND table_type = 'BASE TABLE' " +
                "ORDER BY table_name";

        ResultSet rs = x1.stat.executeQuery(query);

        System.out.println("\n=== Список всех таблиц в базе данных ===");
        int count = 0;
        while (rs.next()) {
            count++;
            String tableName = rs.getString("table_name");
            System.out.println(count + ". " + tableName);
        }

        if (count == 0) {
            System.out.println("Таблиц в базе данных не найдено");
        } else {
            System.out.println("Всего таблиц: " + count);
        }

        rs.close();
    }
}
class excel extends treug{
    void exel(sozdanie x1,treug x2, fakt x3) throws SQLException {
        if (x1.stat == null) {
            throw new SQLException("Statement не инициализирован");
        }

        String selectSQL = "SELECT tt1, tt2, tt3, tt4, tt5, tt6, tt7, tt8, tt9 FROM " + x1.tablename;
        ResultSet rs = x1.stat.executeQuery(selectSQL);

        String filePath = System.getProperty("user.home") + "/Desktop/table_" + x1.tablename + ".csv";

        try (java.io.PrintWriter writer = new java.io.PrintWriter(
                new java.io.OutputStreamWriter(new java.io.FileOutputStream(filePath), "UTF-8"))) {
            writer.print('\ufeff');
            writer.println("A;B;C;S;P;Type;X;X!!;X!!");
            while (rs.next()) {
                String type = rs.getString("tt6");
                String typeText = "";
                if (type != null && type.equals("priamougol")) {
                    typeText = "Прямоугольный";
                } else if (type != null && type.equals("nepriamougol")) {
                    typeText = "Непрямоугольный";
                }
                writer.printf("%d;%d;%d;%.2f;%d;%s;%d;%d;%d%n",
                        rs.getInt("tt1"),
                        rs.getInt("tt2"),
                        rs.getInt("tt3"),
                        rs.getDouble("tt4"),
                        rs.getInt("tt5"),
                        typeText,
                        rs.getInt("tt7"),
                        rs.getLong("tt8"),
                        rs.getLong("tt9")
                );
            }
            System.out.println("\n Данные успешно экспортированы в CSV!");
            System.out.println(" Файл сохранен: " + filePath);
            System.out.println(" При открытии в Excel выберите:");
            System.out.println("   - Кодировка: UTF-8");
            System.out.println("   - Разделитель: точка с запятой (;)");

        } catch (java.io.IOException e) {
            System.out.println(" Ошибка: " + e.getMessage());
        } finally {
            rs.close();
        }
    }
}