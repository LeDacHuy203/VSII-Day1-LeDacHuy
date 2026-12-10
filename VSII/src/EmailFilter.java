import java.util.ArrayList;

public class EmailFilter {
    /**
     * Lọc các chuỗi chứa ký tự '@' và chuẩn hóa theo quy tắc giữ phần trước '@' cuối cùng
     * (đã xóa các '@' thừa) rồi nối với "@...".
     */

    public final static String EMAIL_SUFFIX = "@...";
    public final static String EMAIL_AT = "@";
    public final static String EMAIL_EMPTY = "";
    public final static int ZERO = 0 ;
    public static ArrayList<String> normalizeEmails(ArrayList<String> list) {
        ArrayList<String> newList = new ArrayList<>();
        if (list == null) {
            return newList;
        }

        for (String email : list) {
            int lastAt = email.lastIndexOf(EMAIL_AT);
            if (lastAt != -1) {
                    String prefix = email.substring(ZERO, lastAt).replace(EMAIL_AT, EMAIL_EMPTY);
                    newList.add(prefix + EMAIL_SUFFIX);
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
        System.out.println("Danh sách mới sau khi chuẩn hóa:");
        for (String email : newList) {
            System.out.println(email);
        }
    }
}
