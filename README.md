# UTS-Algoritma-Pemrograman-T.Elektro-2026
Fitriana Octaviani (2609076027)

Teknik Elektro kelas Ganjil

# Latar Belakang
Dewasa ini, terutama sebagai mahasiswa rantau yang perlu mengelola keuangan secara terstruktur, sistem pengelolaan keuangan pintar menjadi suatu sistem sederhana yang bisa menjadi titik terang dari permasalahan keuangan mahasiswa. Seringkali kita merasa uang yang kita keluarkan untuk keperluan sehari-hari sudah sesuai porsinya. Namun, saat melakukan pengecekan berkala—mungkin satu sampai tiga kali sebulan—pada keuangan, nominal yang tersisa lebih dari perkiraan kita. Permasalahan inilah yang kemudian mendasari konsep sistem pengelola keuangan sederhana. 

Sistem ini bekerja dalam bentuk widget dan akan memproses perhitungan dengan meminta serta membaca input dari pengguna setiap pengguna membuka smartphone miliknya. Setelah sistem mendapatkan input dari pengguna, sistem akan melakukan perhitungan dan mengelompokkan input menjadi dua, yaitu pemasukan dan pengeluaran. Untuk pengeluaran, akan dikelompokkan lagi menjadi tiga, yaitu kebutuhan primer, kebutuhan lainnya, dan dana darurat. Setelah perhitungan dan pengelompokkan dilakukan, sistem akan memberikan notifikasi hasil perhitungan dengan kategori aman, mulailah berhemat, dan bahaya. Selain itu, sistem ini juga mencegah pengeluaran di atas ¾ kali dari saldo awal bulan dengan mengunci aplikasi m-banking sampai ada input pemasukan dari pengguna. 

Kekurangan dari sistem ini adalah penggunaan input manual yang rawan human error dan sistem penguncian aplikasi m-banking yang masih bisa dicurangi pengguna. Selain kekurangan-kekuranagan tersebut, sistem ini diharapkan dapat membantu para mahasiswa rantau yang benar-benar perlu mengelola keuangannya dengan baik dan terstruktur. 

# Algoritma
1.	Mulai.
2.	Masukkan saldo awal.
3.	Tanya apakah ada perubahan saldo.

		•	Jika ada, maka lanjutkan program ke langkah keempat.
 		•	Jika tidak ada, maka hentikan program selama 10 menit dan ulangi langkah ketiga.
  
4.	Masukkan besar perubahan saldo.
5.	Tanya apakah perubahan termasuk pengeluaran.

		•	Jika iya, maka saldo akan dikurangi besar perubahan lalu tanya apakah termasuk kebutuhan primer atau dana darurat. 
  			o	Jika merupakan kebutuhan primer, maka tambahkan besar perubahan ke total kebutuhan primer yang dikeluarkan dan lanjutkan ke langkah keenam.
  			o	Jika merupakan dana darurat, maka tambahkan besar perubahan ke total dana darurat yang dikeluarkan dan lanjutkan ke langkah keenam.
  			o	Jika bukan merupakan kebutuhan primer maupun dana darurat, maka tambahkan besar perubahan ke total pengeluaran lainnya dan lanjutkan ke langkah keenam.
		•	Jika tidak, maka tambahkan besar perubahan ke saldo dan lanjutkan ke langkah ketujuh.
  
6.	Bandingkan saldo awal dengan saldo sekarang.

		•	Jika saldo lebih besar dari 75% saldo awal, maka tampilkan pesan “aman” dan lanjutkan ke langkah ketujuh.
		•	Jika saldo lebih besar dari 50% saldo awal, maka tampilkan pesan “mulai berhemat” dan lanjutkan ke langkah ketujuh.
		•	Jika saldo lebih besar dari 25 % saldo awal, maka tampilkan pesan “bahaya” dan lanjutkan ke langkah ketujuh.
		•	Jika saldo tidak memenuhi ketiga kondisi sebelumnya, maka m-banking akan terkunci. Tunggu 2 jam dan tanya apakah ingin membuka kunci.
			o	Jika iya, maka minta masukan tambahan saldo.
  						Jika total saldo setelah ditambahkan lebih dari 25% saldo awal, maka buka kuncinya dan ulangi langkah ketiga.
  						Jika total saldo setelah ditambahkan tidak lebih dari 25% saldo awal, maka m-banking akan tetap terkunci dan program menunggu 2 jam sebelum menanyakan kembali.
  			o	Jika tidak, program akan menunggu 2 jam sebelum menanyakan kembali.
    
7.	Tampilkan total kebutuuhan primer, total dana darurat, total pengeluaran lainnya, total saldo awal, total saldo akhir, dan pesan “yey salam hemat!”.
8.	Selesai.

# Flowchart
<img width="975" height="1346" alt="image" src="https://github.com/user-attachments/assets/62c46d05-7d92-4256-84fb-a290d8f96b13" />
