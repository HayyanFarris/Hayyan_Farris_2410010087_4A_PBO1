# Proyek Akhir Pemrograman Berorientasi Objek 1

Proyek ini adalah aplikasi **Sistem Administrasi Kependudukan & Pajak Bumi dan Bangunan (PBB)** menggunakan Java sebagai tugas akhir mata kuliah Pemrograman Berorientasi Objek 1.

---

## Deskripsi

Aplikasi ini menyediakan menu interaktif berbasis teks untuk:
- Menambah data penduduk
- Menambah data wajib pajak beserta properti tanah/bangunan
- Menampilkan semua data dengan format tabel
- Menghitung estimasi Pajak Penghasilan berdasarkan penghasilan tahunan
- Menyimpan seluruh data penduduk dan wajib pajak ke file
- Membaca kembali data dari file

Aplikasi mengimplementasikan seluruh konsep wajib Pemrograman Berorientasi Objek (OOP):
- Class
- Object
- Atribut
- Constructor
- Mutator (setter)
- Accessor (getter)
- Encapsulation
- Inheritance
- Polymorphism (overloading & overriding)
- Seleksi (if-else, switch-case)
- Perulangan (for-each, while, do-while)
- IO Sederhana (Scanner, print) dan IO Stream/File (BufferedReader, BufferedWriter)
- Array/ArrayList dan relasi antar kelas
- Error Handling (try-catch)

---

## Penjelasan Kode

Berikut adalah bagian-bagian kode yang merepresentasikan setiap konsep OOP.

### 1. Class
**Class** adalah blueprint atau cetakan untuk membuat objek. Proyek ini memiliki enam class: `Penduduk`, `WajibPajak`, `PBB`, `PBB_TanahBangunan`, `DataPenduduk`, dan `App`.

```java
public class Penduduk { ... }
public class WajibPajak extends Penduduk { ... }
public abstract class PBB { ... }
public class PBB_TanahBangunan extends PBB { ... }
public class DataPenduduk { ... }
public class App { ... }
```

### 2. Object
**Object** adalah instance dari class. Dibuat dengan keyword `new`. Contoh pembuatan objek pada program:

```java
Penduduk p = new Penduduk("123", "Budi", "Jl. Melati");
WajibPajak wp = new WajibPajak("456", "Ani", "Jl. Anggrek", "12.345.678.9-012.000");
PBB_TanahBangunan pbb = new PBB_TanahBangunan("OP-001", 200, 150, 500000, 400000);
```

### 3. Atribut
**Atribut** adalah variabel yang dimiliki oleh class. Semua atribut di proyek ini bersifat `private` sebagai bagian dari Encapsulation.

```java
public class Penduduk {
    private String nik;
    private String nama;
    private String alamat;
    ...
}

public class WajibPajak extends Penduduk {
    private String npwp;
    private PBB dataPBB;
    ...
}

public class PBB_TanahBangunan extends PBB {
    private double luasTanah;
    private double luasBangunan;
    private double njopTanah;
    private double njopBangunan;
    ...
}

public class DataPenduduk {
    private ArrayList<Penduduk> daftarPenduduk;
    private ArrayList<WajibPajak> daftarWP;
    ...
}
```

### 4. Constructor
**Constructor** adalah method spesial yang dijalankan saat objek dibuat, digunakan untuk menginisialisasi atribut. Terdapat constructor default (tanpa parameter) dan constructor berparameter.

```java
// Penduduk.java
public Penduduk() { ... }
public Penduduk(String nik, String nama, String alamat) {
    this.nik = nik;
    this.nama = nama;
    this.alamat = alamat;
}

// PBB_TanahBangunan.java
public PBB_TanahBangunan(String nop, double luasTanah, double luasBangunan,
                          double njopTanah, double njopBangunan) { ... }

// WajibPajak.java
public WajibPajak(String nik, String nama, String alamat, String npwp) {
    super(nik, nama, alamat);
    this.npwp = npwp;
}
```

### 5. Mutator (Setter)
**Mutator** adalah method untuk mengubah nilai atribut setelah objek dibuat.

```java
public void setNama(String nama) { this.nama = nama; }
public void setNpwp(String npwp) { this.npwp = npwp; }
public void setDataPBB(PBB dataPBB) { this.dataPBB = dataPBB; }
public void setLuasTanah(double luasTanah) { this.luasTanah = luasTanah; }
```

### 6. Accessor (Getter)
**Accessor** adalah method untuk mengambil nilai atribut.

```java
public String getNama() { return nama; }
public String getNpwp() { return npwp; }
public PBB getDataPBB() { return dataPBB; }
public double getLuasTanah() { return luasTanah; }
```

### 7. Encapsulation
**Encapsulation** menyembunyikan data internal dengan menjadikan atribut `private` dan hanya menyediakan akses melalui getter/setter.

```java
private String nik;
private String nama;
private String alamat;
// akses hanya melalui getNik() / setNik(), dll.
```

### 8. Inheritance
**Inheritance** atau pewarisan memungkinkan sebuah class mewarisi properti dan method dari class induk.

- `WajibPajak` mewarisi `Penduduk`
- `PBB_TanahBangunan` mewarisi `PBB` (abstract class)

```java
public class WajibPajak extends Penduduk { ... }
public class PBB_TanahBangunan extends PBB { ... }
```

### 9. Polymorphism
**Polymorphism** berarti satu nama method dapat memiliki banyak bentuk.

- **Overriding**: Method `hitungPajak()` yang dideklarasikan abstrak di `PBB` di-override di `PBB_TanahBangunan` dengan perhitungan yang nyata.
- **Overloading**: Method `hitungPajak(double penghasilan)` di `WajibPajak` memiliki nama yang sama dengan method abstrak `hitungPajak()` di kelas `PBB`, tetapi dengan parameter berbeda.

```java
// PBB.java (abstrak)
public abstract double hitungPajak();

// PBB_TanahBangunan.java (overriding)
@Override
public double hitungPajak() {
    // rumus PBB
}

// WajibPajak.java (overloading)
public double hitungPajak(double penghasilan) {
    // menghitung pajak penghasilan
}
```

### 10. Seleksi
**Seleksi** membuat keputusan berdasarkan kondisi.

- `if-else` di perhitungan PBB dan pajak penghasilan
- `switch-case` di menu utama (`App.java`)

```java
// Seleksi tarif PBB
if (totalNJOP > 1_000_000_000) {
    tarif = 0.003;
} else {
    tarif = 0.001;
}

// Seleksi menu
switch (pilihan) {
    case 1: tambahPenduduk(scanner); break;
    case 2: tambahWajibPajak(scanner); break;
    ...
}
```

### 11. Perulangan
**Perulangan** menjalankan blok kode berulang kali.

- `for-each` untuk menampilkan seluruh data di `DataPenduduk.tampilSemuaData()`
- `while` untuk membaca semua baris file
- `do-while` untuk menu utama

```java
// for-each
for (Penduduk p : daftarPenduduk) {
    System.out.printf(...);
}

// while
while ((line = br.readLine()) != null) {
    // proses baris
}

// do-while menu
do {
    ...
} while (pilihan != 0);
```

### 12. IO Sederhana, IO Stream dan File
**IO Sederhana**: `Scanner` untuk input keyboard, `System.out.println`/`printf` untuk output.

**IO Stream & File**: `BufferedReader`/`FileReader` untuk membaca file, `BufferedWriter`/`FileWriter` untuk menyimpan file.

```java
// Input keyboard
Scanner scanner = new Scanner(System.in);
System.out.print("NIK: ");
String nik = scanner.nextLine();

// Membaca file
try (BufferedReader br = new BufferedReader(new FileReader(FILE_INPUT))) {
    String line;
    while ((line = br.readLine()) != null) { ... }
}

// Menulis file
try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_OUTPUT))) {
    bw.write("...");
}
```

### 13. Array dan ArrayList (untuk menghubungkan class)
- **ArrayList** digunakan di `DataPenduduk` untuk menyimpan banyak objek `Penduduk` dan `WajibPajak`.
- **Relasi antar kelas**: `WajibPajak` memiliki atribut `dataPBB` yang merupakan objek bertipe `PBB` (hubungan has‑a).

```java
// DataPenduduk.java
private ArrayList<Penduduk> daftarPenduduk = new ArrayList<>();
private ArrayList<WajibPajak> daftarWP = new ArrayList<>();

// WajibPajak.java
private PBB dataPBB;  // menghubungkan WajibPajak ke PBB
```

### 14. Error Handling
**Error Handling** menangani kesalahan saat runtime dengan `try-catch`.

- `IOException` saat file tidak ditemukan/gagal baca/tulis
- `NumberFormatException` saat parsing angka gagal
- `InputMismatchException` jika input menu bukan angka

```java
// Penanganan baca file
try {
    bacaFilePenduduk(FILE_INPUT);
} catch (IOException e) {
    System.err.println("Terjadi kesalahan I/O: " + e.getMessage());
}

// Penanganan input menu
try {
    pilihan = scanner.nextInt();
} catch (InputMismatchException e) {
    System.err.println("Harap masukkan angka!");
    scanner.nextLine();
    continue;
}

// Penanganan parsing double
try {
    luasTanah = Double.parseDouble(sc.nextLine());
} catch (NumberFormatException e) {
    System.err.println("Input angka tidak valid.");
}
```

---

## Usulan nilai

| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
| 15  | IO StreamFile  |         |
|     | **TOTAL**      | **100** |

---

## Pembuat

Nama: Hayyan Farris  
NPM : 2410010087
Kelas: 4A TI REG PAGI BANJARBARU
