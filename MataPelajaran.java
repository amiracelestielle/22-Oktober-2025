public class MataPelajaran {
    public static void main(String[] args) {
        String[] mataPelajaran = new String[6];
        mataPelajaran[0] = "Matematika";
        mataPelajaran[1] = "Fisika";
        mataPelajaran[2] = "Bahasa Inggris";
        mataPelajaran[3] = "Produktif";
        mataPelajaran[4] = "Olah Raga";
        mataPelajaran[5] = "Bahasa Indonesia";

        System.out.println("====List Mata Pelajaran====");
        for (int i = 0; i < mataPelajaran.length; i++){
            System.out.println(i + mataPelajaran[i]);
        }
    }
}
