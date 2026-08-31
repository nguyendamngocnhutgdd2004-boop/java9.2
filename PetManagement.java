package ra.presentation;

import ra.entity.Pet;
import ra.entity.Dog;
import ra.entity.Cat;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PetManagement {
    private static final List<Pet> petList = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.class.in);
        int choice;

        do {
            System.out.println("\n*********************QUAN LY THU CUNG********************");
            System.out.println("1. Hien thi danh sach thu cung");
            System.out.println("2. Them thu cung");
            System.out.println("3. Goi tieng keu");
            System.out.println("4. Xoa thu cung");
            System.out.println("5. Tim thu cung theo ten");
            System.out.println("6. Thoat");
            System.out.print("Lua chon cua ban: ");
            
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                choice = 0;
            }

            switch (choice) {
                case 1:
                    displayAllPets();
                    break;
                case 2:
                    addNewPet(scanner);
                    break;
                case 3:
                    makePetsSpeak();
                    break;
                case 4:
                    deletePet(scanner);
                    break;
                case 5:
                    searchPetByName(scanner);
                    break;
                case 6:
                    System.out.println("Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le. Vui long chon lai (1-6).");
            }
        } while (choice != 6);
    }

    // Chuc nang 1: Hien thi danh sach thu cung
    private static void displayAllPets() {
        if (petList.isEmpty()) {
            System.out.println("Danh sach thu cung dang trong.");
            return;
        }
        System.out.println("--- Danh sach thu cung ---");
        for (Pet pet : petList) {
            pet.displayData();
        }
    }

    // Chuc nang 2: Them thu cung (Dog hoac Cat)
    private static void addNewPet(Scanner scanner) {
        System.out.println("Chon loai thu cung muon them:");
        System.out.println("1. Them Cho (Dog)");
        System.out.println("2. Them Meo (Cat)");
        System.out.print("Lua chon cua ban: ");
        int type;
        try {
            type = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            type = 0;
        }

        Pet pet = null;
        if (type == 1) {
            pet = new Dog();
        } else if (type == 2) {
            pet = new Cat();
        } else {
            System.out.println("Lua chon loai thu cung khong hop le.");
            return;
        }

        pet.inputData(scanner, petList);
        petList.add(pet);
        System.out.println("Them thu cung thanh cong!");
    }

    // Chuc nang 3: Goi tieng keu (Tinh da hinh: goi dong loat speak)
    private static void makePetsSpeak() {
        if (petList.isEmpty()) {
            System.out.println("Khong co thu cung nao de phat tieng keu.");
            return;
        }
        System.out.println("--- Tieng keu cua cac thu cung trong cua hang ---");
        for (Pet pet : petList) {
            System.out.print("Thu cung " + pet.getPetId() + " keu: ");
            pet.speak(); // Tinh Da hinh (Polymorphism) duoc ap dung o day
        }
    }

    // Chuc nang 4: Xoa thu cung theo Ma
    private static void deletePet(Scanner scanner) {
        System.out.print("Nhap ma thu cung can xoa: ");
        String id = scanner.nextLine().trim();
        int index = findIndexById(id);

        if (index == -1) {
            System.out.println("Ma thu cung khong ton tai!");
            return;
        }

        petList.remove(index);
        System.out.println("Xoa thu cung thanh cong!");
    }

    // Chuc nang 5: Tim thu cung theo ten
    private static void searchPetByName(Scanner scanner) {
        System.out.print("Nhap ten thu cung can tim: ");
        String searchName = scanner.nextLine().trim().toLowerCase();
        int count = 0;

        System.out.println("--- Ket qua tim kiem ---");
        for (Pet pet : petList) {
            if (pet.getPetName().toLowerCase().contains(searchName)) {
                pet.displayData();
                count++;
            }
        }
        System.out.println("Tong so luong thu cung tim thay: " + count);
    }

    // Ham tro giup: Tim vi tri index cua thu cung qua ID
    private static int findIndexById(String id) {
        for (int i = 0; i < petList.size(); i++) {
            if (petList.get(i).getPetId().equalsIgnoreCase(id)) {
                return i;
            }
        }
        return -1;
    }
}
