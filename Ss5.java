import java.util.Scanner;

public class Ss5 {
    public static boolean isValidStudentId(String newId){
        return newId.matches("B\\d{7}");
    }

    public static void main(String[] args) {
        int choice = 0;
        String[] studentId = new String[100];
        int studentAmount = 0;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("-----MENU-----");
            System.out.println("1. Hiển thị danh sách sinh viên");
            System.out.println("2. Thêm mới sinh viên");
            System.out.println("3. Cập nhật sinh viên");
            System.out.println("4. Xóa sinh viên");
            System.out.println("5. Tìm kiếm sinh viên");
            System.out.println("6. Thoát");
            System.out.print("Nhập lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice){
                //Hiển thị danh sách
                case 1:
                    if (studentAmount == 0){
                        System.out.println("Chưa có sinh viên nào được thêm vào");
                    } else {
                        for (int i = 0; i < studentAmount; i++){
                            System.out.println(studentId[i]);
                        }
                    }
                    break;

                //Thêm mới mã sinh viên
                case 2:
                    do {
                        System.out.print("Nhập mã số sinh viên bạn muốn thêm: ");
                        String newId = sc.nextLine();
                        if (!isValidStudentId(newId)){
                            System.out.println("Mã sinh viên không hợp lệ. Vui lòng nhập lại!");
                        } else {
                            studentId[studentAmount] = newId;
                            System.out.println("Thêm thành công");
                            studentAmount ++;
                            break;
                        }
                    } while (true);
                    break;

                //Cập nhật mã sinh viên
                case 3:
                    do {
                        System.out.print("Nhập vị trí mã sinh viên cần sửa: ");
                        int locateId = Integer.parseInt(sc.nextLine());
                        if (locateId <= 0){
                            System.out.println("Vị trí không hợp lệ. Vui lòng nhập lại");
                        } else {
                            do {
                                System.out.print("Nhập mã sinh viên muốn sửa: ");
                                String updateId = sc.nextLine();
                                if (!isValidStudentId(updateId)){
                                    System.out.println("Mã sinh viên không hợp lệ. Vui lòng nhập lại!");
                                } else {
                                    studentId[locateId - 1] = updateId;
                                    System.out.println("Sửa thành công");
                                    break;
                                }
                            } while (true);
                            break;
                        }
                    } while (true);
                    break;

                //Xóa mã sinh viên
                case 4:
                    boolean check = false;
                    System.out.print("Nhập mã sinh viên cần xóa: ");
                    String deleteId = sc.nextLine();
                    for (int i = 0; i < studentAmount; i++){
                        if (studentId[i].equals(deleteId)){
                            studentId[i] = studentId[i+1];
                            studentAmount--;
                            check = true;
                            break;
                        }
                    }
                    if (!check) {
                        System.out.println("Không tìm thấy mã sinh viên hợp lệ");
                    } else {
                        System.out.println("Xóa thành công");
                    }
                    break;

                //Tìm kiếm
                case 5:

                    break;

                case 6:
                    System.out.println("Thoát chương trình");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ.");
                    break;
            }
        } while (true);
    }
}
