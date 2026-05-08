import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);
    static NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    // Array untuk menyimpan data menu restoran
    static Menu[] daftarMenu = {
        new Menu("Nasi Padang", 28000, "Makanan"),
        new Menu("Ayam Geprek", 25000, "Makanan"),
        new Menu("Sate Ayam", 30000, "Makanan"),
        new Menu("Mie Goreng", 22000, "Makanan"),

        new Menu("Es Teh", 8000, "Minuman"),
        new Menu("Es Jeruk", 10000, "Minuman"),
        new Menu("Kopi Susu", 18000, "Minuman"),
        new Menu("Jus Alpukat", 20000, "Minuman")
    };

    // Variabel menyimpan pesanan
    static Menu pesananMenu1;
    static Menu pesananMenu2;
    static Menu pesananMenu3;
    static Menu pesananMenu4;

    static int jumlah1;
    static int jumlah2;
    static int jumlah3;
    static int jumlah4;

    static double subtotal;
    static double diskon;
    static double promoMinuman;
    static double totalSetelahPotongan;
    static double pajak;
    static double biayaPelayanan;
    static double totalBayar;

    static String keteranganPromoMinuman = "Tidak ada promo minuman";

    public static void main(String[] args) {
        tampilkanDaftarMenu();
        inputPesanan();
        hitungTotalBiaya();
        cetakStruk();
    }

    static void tampilkanDaftarMenu() {
        System.out.println("======================================");
        System.out.println("           DAFTAR MENU RESTORAN       ");
        System.out.println("======================================");

        System.out.println("\nKategori Makanan:");
        System.out.println("1. " + daftarMenu[0].getNama() + " - " + formatRupiah(daftarMenu[0].getHarga()));
        System.out.println("2. " + daftarMenu[1].getNama() + " - " + formatRupiah(daftarMenu[1].getHarga()));
        System.out.println("3. " + daftarMenu[2].getNama() + " - " + formatRupiah(daftarMenu[2].getHarga()));
        System.out.println("4. " + daftarMenu[3].getNama() + " - " + formatRupiah(daftarMenu[3].getHarga()));

        System.out.println("\nKategori Minuman:");
        System.out.println("5. " + daftarMenu[4].getNama() + " - " + formatRupiah(daftarMenu[4].getHarga()));
        System.out.println("6. " + daftarMenu[5].getNama() + " - " + formatRupiah(daftarMenu[5].getHarga()));
        System.out.println("7. " + daftarMenu[6].getNama() + " - " + formatRupiah(daftarMenu[6].getHarga()));
        System.out.println("8. " + daftarMenu[7].getNama() + " - " + formatRupiah(daftarMenu[7].getHarga()));

        System.out.println("\nCatatan:");
        System.out.println("- Format input pesanan: Nama Menu = Jumlah");
        System.out.println("- Contoh: Nasi Padang = 2");
        System.out.println("- Maksimal 4 pesanan");
        System.out.println("- Ketik - jika tidak ingin mengisi pesanan berikutnya");
        System.out.println();
    }

    static void inputPesanan() {
        System.out.println("======================================");
        System.out.println("             INPUT PESANAN            ");
        System.out.println("======================================");

        System.out.print("Pesanan 1: ");
        String dataPesanan1 = input.nextLine();
        prosesPesanan(dataPesanan1, 1);

        System.out.print("Pesanan 2: ");
        String dataPesanan2 = input.nextLine();
        prosesPesanan(dataPesanan2, 2);

        System.out.print("Pesanan 3: ");
        String dataPesanan3 = input.nextLine();
        prosesPesanan(dataPesanan3, 3);

        System.out.print("Pesanan 4: ");
        String dataPesanan4 = input.nextLine();
        prosesPesanan(dataPesanan4, 4);
    }

    static void prosesPesanan(String dataPesanan, int nomorPesanan) {
        dataPesanan = dataPesanan.trim();

        if (dataPesanan.equals("-") || dataPesanan.equals("")) {
            simpanPesanan(nomorPesanan, null, 0);
        } else {
            // Nested if untuk memvalidasi format input
            if (dataPesanan.contains("=")) {
                String[] bagianPesanan = dataPesanan.split("=");

                if (bagianPesanan.length == 2) {
                    String namaMenu = bagianPesanan[0].trim();
                    String jumlahText = bagianPesanan[1].trim();

                    try {
                        int jumlah = Integer.parseInt(jumlahText);

                        if (jumlah > 0) {
                            Menu menuDipilih = cariMenu(namaMenu);

                            if (menuDipilih != null) {
                                simpanPesanan(nomorPesanan, menuDipilih, jumlah);
                            } else {
                                System.out.println("Menu pada pesanan ke-" + nomorPesanan + " tidak ditemukan.");
                                simpanPesanan(nomorPesanan, null, 0);
                            }
                        } else {
                            System.out.println("Jumlah pada pesanan ke-" + nomorPesanan + " harus lebih dari 0.");
                            simpanPesanan(nomorPesanan, null, 0);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Jumlah pada pesanan ke-" + nomorPesanan + " harus berupa angka.");
                        simpanPesanan(nomorPesanan, null, 0);
                    }
                } else {
                    System.out.println("Format pesanan ke-" + nomorPesanan + " tidak valid.");
                    simpanPesanan(nomorPesanan, null, 0);
                }
            } else {
                System.out.println("Format pesanan ke-" + nomorPesanan + " harus menggunakan tanda =.");
                simpanPesanan(nomorPesanan, null, 0);
            }
        }
    }

    static void simpanPesanan(int nomorPesanan, Menu menu, int jumlah) {
        // Switch case untuk menentukan pesanan ke berapa yang disimpan
        switch (nomorPesanan) {
            case 1:
                pesananMenu1 = menu;
                jumlah1 = jumlah;
                break;
            case 2:
                pesananMenu2 = menu;
                jumlah2 = jumlah;
                break;
            case 3:
                pesananMenu3 = menu;
                jumlah3 = jumlah;
                break;
            case 4:
                pesananMenu4 = menu;
                jumlah4 = jumlah;
                break;
            default:
                System.out.println("Nomor pesanan tidak valid.");
                break;
        }
    }

    static Menu cariMenu(String namaMenu) {
        // Struktur if-else if untuk mencari menu berdasarkan nama
        if (namaMenu.equalsIgnoreCase(daftarMenu[0].getNama())) {
            return daftarMenu[0];
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[1].getNama())) {
            return daftarMenu[1];
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[2].getNama())) {
            return daftarMenu[2];
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[3].getNama())) {
            return daftarMenu[3];
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[4].getNama())) {
            return daftarMenu[4];
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[5].getNama())) {
            return daftarMenu[5];
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[6].getNama())) {
            return daftarMenu[6];
        } else if (namaMenu.equalsIgnoreCase(daftarMenu[7].getNama())) {
            return daftarMenu[7];
        } else {
            return null;
        }
    }

    static void hitungTotalBiaya() {
        double totalItem1 = hitungTotalPerItem(pesananMenu1, jumlah1);
        double totalItem2 = hitungTotalPerItem(pesananMenu2, jumlah2);
        double totalItem3 = hitungTotalPerItem(pesananMenu3, jumlah3);
        double totalItem4 = hitungTotalPerItem(pesananMenu4, jumlah4);

        subtotal = totalItem1 + totalItem2 + totalItem3 + totalItem4;

        if (subtotal > 0) {
            biayaPelayanan = 20000;

            if (subtotal > 100000) {
                diskon = subtotal * 0.10;
            } else {
                diskon = 0;
            }

            if (subtotal > 50000) {
                promoMinuman = hitungPromoMinuman();
            } else {
                promoMinuman = 0;
                keteranganPromoMinuman = "Tidak memenuhi syarat promo minuman";
            }

            totalSetelahPotongan = subtotal - diskon - promoMinuman;

            if (totalSetelahPotongan < 0) {
                totalSetelahPotongan = 0;
            }

            pajak = totalSetelahPotongan * 0.10;
            totalBayar = totalSetelahPotongan + pajak + biayaPelayanan;
        } else {
            biayaPelayanan = 0;
            diskon = 0;
            promoMinuman = 0;
            totalSetelahPotongan = 0;
            pajak = 0;
            totalBayar = 0;
            keteranganPromoMinuman = "Tidak ada pesanan valid";
        }
    }

    static double hitungTotalPerItem(Menu menu, int jumlah) {
        if (menu != null) {
            return menu.getHarga() * jumlah;
        } else {
            return 0;
        }
    }

    static double hitungPromoMinuman() {
        double promo1 = nilaiPromoMinuman(pesananMenu1, jumlah1);
        double promo2 = nilaiPromoMinuman(pesananMenu2, jumlah2);
        double promo3 = nilaiPromoMinuman(pesananMenu3, jumlah3);
        double promo4 = nilaiPromoMinuman(pesananMenu4, jumlah4);

        double promoTerbesar = 0;
        keteranganPromoMinuman = "Tidak ada minuman dengan jumlah minimal 2";

        if (promo1 > 0) {
            promoTerbesar = promo1;
            keteranganPromoMinuman = buatKeteranganPromo(pesananMenu1, jumlah1);
        }

        if (promo2 > promoTerbesar) {
            promoTerbesar = promo2;
            keteranganPromoMinuman = buatKeteranganPromo(pesananMenu2, jumlah2);
        }

        if (promo3 > promoTerbesar) {
            promoTerbesar = promo3;
            keteranganPromoMinuman = buatKeteranganPromo(pesananMenu3, jumlah3);
        }

        if (promo4 > promoTerbesar) {
            promoTerbesar = promo4;
            keteranganPromoMinuman = buatKeteranganPromo(pesananMenu4, jumlah4);
        }

        return promoTerbesar;
    }

    static double nilaiPromoMinuman(Menu menu, int jumlah) {
        // Nested if untuk mengecek apakah pesanan termasuk minuman dan jumlahnya memenuhi promo
        if (menu != null) {
            if (menu.getKategori().equalsIgnoreCase("Minuman")) {
                if (jumlah >= 2) {
                    int jumlahGratis = jumlah / 2;
                    return jumlahGratis * menu.getHarga();
                }
            }
        }

        return 0;
    }

    static String buatKeteranganPromo(Menu menu, int jumlah) {
        int jumlahGratis = jumlah / 2;
        return "Beli 1 Gratis 1 untuk " + menu.getNama() + " sebanyak " + jumlahGratis + " item gratis";
    }

    static void cetakStruk() {
        System.out.println();
        System.out.println("======================================");
        System.out.println("              STRUK PESANAN           ");
        System.out.println("======================================");

        cetakDetailPesanan(pesananMenu1, jumlah1);
        cetakDetailPesanan(pesananMenu2, jumlah2);
        cetakDetailPesanan(pesananMenu3, jumlah3);
        cetakDetailPesanan(pesananMenu4, jumlah4);

        System.out.println("--------------------------------------");
        System.out.println("Subtotal Pesanan       : " + formatRupiah(subtotal));

        if (diskon > 0) {
            System.out.println("Diskon 10%             : -" + formatRupiah(diskon));
        } else {
            System.out.println("Diskon 10%             : " + formatRupiah(0));
        }

        if (promoMinuman > 0) {
            System.out.println("Promo Minuman          : -" + formatRupiah(promoMinuman));
            System.out.println("Keterangan Promo       : " + keteranganPromoMinuman);
        } else {
            System.out.println("Promo Minuman          : " + formatRupiah(0));
            System.out.println("Keterangan Promo       : " + keteranganPromoMinuman);
        }

        System.out.println("Total Setelah Potongan : " + formatRupiah(totalSetelahPotongan));
        System.out.println("Pajak 10%              : " + formatRupiah(pajak));
        System.out.println("Biaya Pelayanan        : " + formatRupiah(biayaPelayanan));
        System.out.println("--------------------------------------");
        System.out.println("TOTAL BAYAR            : " + formatRupiah(totalBayar));
        System.out.println("======================================");
        System.out.println("Terima kasih sudah memesan.");
    }

    static void cetakDetailPesanan(Menu menu, int jumlah) {
        if (menu != null) {
            double totalItem = hitungTotalPerItem(menu, jumlah);

            System.out.println(menu.getNama() + " [" + menu.getKategori() + "]");
            System.out.println(jumlah + " x " + formatRupiah(menu.getHarga()) + " = " + formatRupiah(totalItem));
        }
    }

    static String formatRupiah(double nilai) {
        return rupiah.format(nilai).replace(",00", "");
    }
}