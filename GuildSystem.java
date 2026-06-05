import java.io.*;
import java.util.ArrayList;

public class GuildSystem {

    public static void main(String[] args) {

        // Membuat ArrayList untuk menyimpan member guild
        ArrayList<Member> guildMembers = new ArrayList<>();

        // Menambahkan 3 member secara manual
        guildMembers.add(new Member("M001", "Refalin"));
        guildMembers.add(new Member("M002", "Echa"));
        guildMembers.add(new Member("M003", "Tiarma"));

        // ==========================
        // PROSES SAVE (SERIALIZATION)
        // ==========================

        try (
            ObjectOutputStream oos =
                new ObjectOutputStream(
                    new FileOutputStream("guild_data.dat"))
        ) {

            // Menyimpan seluruh ArrayList ke file
            oos.writeObject(guildMembers);

            System.out.println("Data guild berhasil disimpan!");

        } catch (IOException e) {
            System.out.println("Terjadi error saat menyimpan data.");
            e.printStackTrace();
        }

        // ==========================
        // PROSES LOAD (DESERIALIZATION)
        // ==========================

        try (
            ObjectInputStream ois =
                new ObjectInputStream(
                    new FileInputStream("guild_data.dat"))
        ) {

            // Membaca object dari file
            Object data = ois.readObject();

            // Downcasting menjadi ArrayList<Member>
            ArrayList<Member> loadedMembers =
                (ArrayList<Member>) data;

            System.out.println("\n=== DATA MEMBER HASIL LOAD ===");

            // Foreach untuk menampilkan data
            for (Member member : loadedMembers) {
                System.out.println(
                    "ID : " + member.getId()
                    + " | Nama : " + member.getNama()
                );
            }

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Terjadi error saat membaca data.");
            e.printStackTrace();
        }
    }
}
