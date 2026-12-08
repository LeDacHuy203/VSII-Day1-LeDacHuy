import java.util.ArrayList;

public class Test1 {
    /**
     * Lọc các chuỗi chứa ký tự '@' và chuẩn hóa theo quy tắc giữ phần trước '@' cuối cùng
     * (đã xóa các '@' thừa) rồi nối với "@...".
     */
    public static ArrayList<String> normalizeEmails(ArrayList<String> list) {
        ArrayList<String> newList = new ArrayList<>();
        if (list == null) {
            return newList;
        }

        for (String email : list) {
            if (email != null) {
                int lastAt = email.lastIndexOf("@");
                if (lastAt != -1) {
                    String prefix = email.substring(0, lastAt).replace("@", "");
                    newList.add(prefix + "@...");
                }
            }
        }
        return newList;
    }

    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Java");
        list.add("JavaCore");
        list.add("List");
        list.add("ArrayList");
        list.add("tran.the.dung@vsi-international.com");
        list.add("dungtt@gmail.com");
        list.add("d@ung@vsi-international.com");
        list.add("VietSoftw@re@vsi-international.com");
        list.add("@@@gmail.com");

        ArrayList<String> newList = normalizeEmails(list);

// danh sach moi khi duoc sua
        System.out.println("Danh sach moi sau khi duoc sua: ");
        for (String email : newList) {
            System.out.println(email);
        }
    }
}
