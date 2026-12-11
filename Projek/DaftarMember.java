package Projek;

import java.util.ArrayList;

public class DaftarMember {
    private ArrayList<String> member = new ArrayList<>();

    public boolean isMember(String nama) {
        for (String m : member) if (m.equalsIgnoreCase(nama)) return true;
        return false;
    }

    // Melempar IllegalArgumentException (unchecked) jika nama kosong atau sudah terdaftar
    public void tambah(String nama) {
        if (nama == null || nama.trim().isEmpty())
            throw new IllegalArgumentException("Nama member tidak boleh kosong.");
        if (isMember(nama))
            throw new IllegalArgumentException(nama.trim() + " sudah terdaftar sebagai member.");
        member.add(nama.trim());
    }

    public int jumlah() { return member.size(); }

    public void tampilkan() {
        System.out.println("\n========= DAFTAR MEMBER =========");
        if (member.isEmpty()) {
            System.out.println("Belum ada member terdaftar.");
            return;
        }
        for (int i = 0; i < member.size(); i++)
            System.out.printf("%-4d %s%n", i + 1, member.get(i));
        System.out.println("Total: " + member.size() + " member");
    }
}
