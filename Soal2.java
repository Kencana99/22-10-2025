public class Soal2 {
    public static void main(String[] args) {
        String[]namapelajaran = new String[6];
        int jumlah = namapelajaran.length;

        namapelajaran[0]="IPA";
        namapelajaran[1]="IPS";
        namapelajaran[2]="Bahasa Indonesia";
        namapelajaran[3]="Matematika";
        namapelajaran[4]="Bahasa Inggris";
        namapelajaran[5]="PJOK";

        System.out.println("Daftar Pelajaran Sekolah: ");
        
        for(int i=0; i < jumlah; i++){
            System.out.println(i+1 +  "." + namapelajaran[i]);
        }
        
    }
}
