package main;

import java.util.*;

public class EmployeeManager {
    private ArrayList<Employee> employees = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void insert() {
        String name, gender, position;

        do {
            System.out.print("Input nama karyawan [>=3]: ");
            name = sc.nextLine();
        } while (!name.matches("[a-zA-Z ]{3,}"));

        do {
            System.out.print("Input jenis kelamin [Laki-laki | Perempuan]: ");
            gender = sc.nextLine();
        } while (!gender.equals("Laki-laki") && !gender.equals("Perempuan"));

        do {
            System.out.print("Input jabatan [Manager | Supervisor | Admin]: ");
            position = sc.nextLine();
        } while (!position.equals("Manager") && !position.equals("Supervisor") && !position.equals("Admin"));

        String code = EmployeeUtil.generateCode(employees);
        double salary = EmployeeUtil.baseSalary(position);

        employees.add(new Employee(code, name, gender, position, salary));
        applyBonus(position);

        System.out.println("Berhasil menambahkan karyawan dengan id " + code);
        System.out.println("ENTER to return");
        sc.nextLine();
    }

    public void view() {
        sortByName();
        print();
        System.out.println("ENTER to return");
        sc.nextLine();
    }

    public void update() {
        sortByName();
        print();

        System.out.print("Input nomor urutan karyawan yang ingin diupdate: ");
        int idx = sc.nextInt() - 1;
        sc.nextLine();
        if (idx < 0 || idx >= employees.size()) return;

        Employee e = employees.get(idx);

        System.out.print("Input nama karyawan [>=3 | 0 skip]: ");
        String name = sc.nextLine();
        if (!name.equals("0")) e.setName(name);

        System.out.print("Input jenis kelamin [Laki-laki | Perempuan | 0 skip]: ");
        String gender = sc.nextLine();
        if (!gender.equals("0")) e.setGender(gender);

        System.out.print("Input jabatan [Manager | Supervisor | Admin | 0 skip]: ");
        String pos = sc.nextLine();
        if (!pos.equals("0")) {
            e.setPosition(pos);
            e.setSalary(EmployeeUtil.baseSalary(pos));
            applyBonus(pos);
        }

        System.out.println("Berhasil mengupdate karyawan dengan id " + e.getCode());
        System.out.println("ENTER to return");
        sc.nextLine();
    }

    public void delete() {
        sortByName();
        print();

        System.out.print("Input nomor urutan karyawan yang ingin dihapus: ");
        int idx = sc.nextInt() - 1;
        sc.nextLine();
        if (idx < 0 || idx >= employees.size()) return;

        System.out.println("Karyawan dengan kode " + employees.get(idx).getCode() + " berhasil dihapus");
        employees.remove(idx);
        System.out.println("ENTER to return");
        sc.nextLine();
    }

    private void sortByName() {
        employees.sort(Comparator.comparing(Employee::getName));
    }

    private void print() {
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("| %-3s | %-8s | %-20s | %-12s | %-10s | %-10s |\n",
                "No", "Kode", "Nama", "Gender", "Jabatan", "Gaji");
        System.out.println("--------------------------------------------------------------------------");

        int i = 1;
        for (Employee e : employees) {
            System.out.printf("| %-3d | %-8s | %-20s | %-12s | %-10s | %-10.0f |\n",
                    i++, e.getCode(), e.getName(), e.getGender(), e.getPosition(), e.getSalary());
        }
        System.out.println("--------------------------------------------------------------------------");
    }

    private void applyBonus(String position) {
        ArrayList<Employee> same = new ArrayList<>();
        for (Employee e : employees) {
            if (e.getPosition().equals(position)) same.add(e);
        }

        int bonusCount = (same.size() / 3) * 3;
        double rate = switch (position) {
            case "Manager" -> 0.10;
            case "Supervisor" -> 0.075;
            default -> 0.05;
        };

        for (int i = 0; i < bonusCount; i++) {
            same.get(i).setSalary(EmployeeUtil.baseSalary(position) * (1 + rate));
        }
    }
}