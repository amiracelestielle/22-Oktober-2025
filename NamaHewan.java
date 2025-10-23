public class NamaHewan {
    public static void main(String[] args) {
        String[] namaHewan = {"Kucing" , "Doggy", "Kuda" , "Dolphin", "Kupu-Kupu"};

        System.out.println("====List Nama Hewan====");
        for (int i = 0; i < namaHewan.length; i++){
             if (namaHewan[i].length() > 4) {
            System.out.println(namaHewan[i]);
        } else{
            System.out.println("404 Error");
        }
        }
    }
}
