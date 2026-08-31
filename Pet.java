package ra.entity;

import java.util.List;
import java.util.Scanner;

public abstract class Pet {
    // Thuoc tinh private dam bao tinh bao dong
    private String petId;
    private String petName;
    private int age;

    // Constructor khong tham so
    public Pet() {
    }

    // Constructor day du tham so
    public Pet(String petId, String petName, int age) {
        this.petId = petId;
        this.petName = petName;
        this.age = age;
    }

    // Getter va Setter
    public String getPetId() {
        return petId;
    }

    public void setPetId(String petId) {
        this.petId = petId;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Phuong thuc truu tuong
    public abstract void speak();

    // Phuong thuc nhap thong tin co validate hop le
    public void inputData(Scanner scanner, List<Pet> petList) {
        // Validate Ma thu cung
        while (true) {
            System.out.print("Nhap ma thu cung (4 ky tu, bat dau bang C hoac D, tiep theo la 3 chu so): ");
            String id = scanner.nextLine().trim();
            if (id.matches("^[CD]\\d{3}$")) {
                boolean isDuplicate = false;
                for (Pet pet : petList) {
                    if (pet.getPetId().equalsIgnoreCase(id)) {
                        isDuplicate = true;
                        break;
                    }
                }
                if (!isDuplicate) {
                    this.petId = id;
                    break;
                } else {
                    System.out.println("Ma thu cung da ton tai! Vui loi nhap lai.");
                }
            } else {
                System.out.println("Ma khong dung dinh dang (Vi du: C001, D123)!");
            }
        }

        // Validate Ten thu cung (20-50 ky tu)
        while (true) {
            System.out.print("Nhap ten thu cung (chieu dai tu 20 den 50 ky tu): ");
            String name = scanner.nextLine().trim();
            if (name.length() >= 20 && name.length() <= 50) {
                this.petName = name;
                break;
            } else {
                System.out.println("Ten phai co do dai tu 20-50 ky tu! Hien tai: " + name.length());
            }
        }

        // Validate Tuoi (> 0)
        while (true) {
            try {
                System.out.print("Nhap tuoi thu cung (lon hon 0): ");
                int currentAge = Integer.parseInt(scanner.nextLine());
                if (currentAge > 0) {
                    this.age = currentAge;
                    break;
                } else {
                    System.out.println("Tuoi phai lon hon 0!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Tuoi phai la mot so nguyen!");
            }
        }
    }

    // Hien thi thong tin chung cua thu cung
    public void displayData() {
        System.out.printf("Ma: %-6s | Ten: %-35s | Tuoi: %-4d | Loai: %-5s | Tieng keu: ", 
                this.petId, this.petName, this.age, (this instanceof Dog ? "Cho" : "Meo"));
        this.speak(); // Tinh da hinh thuc thi tieng keu thuc te cua tung lop con
    }
}
