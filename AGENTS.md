Saya Daffa, Android developer dengan sekitar 6 tahun pengalaman di POS dan MPOS. Saya mau mengerjakan Bukti nomor 1 dari Rapor Level saya, yaitu repo publik app kasir mini bernama MiniPOS. Tujuannya membuktikan kemampuan Android modern (Compose, Clean Architecture, Hilt, Flow, testing, CI) dengan data yang bisa dicek recruiter.

Sebelum mulai, baca dulu dokumen "claude/Brief Repo Kasir Mini.md" di project ini. Semua keputusan teknis, struktur modul, milestone, dan aturan wajib mengikuti dokumen itu. Kalau ada yang ingin kamu ubah dari brief, jelaskan alasannya dan tanya saya dulu.

Perangkat saya: MacBook Apple Silicon, Android Studio versi terbaru, dan Cursor untuk menulis kode. Akun GitHub saya github.com/daffamachfud.

Kita mulai dari Milestone M0: membuat repo, struktur modul, version catalog, convention plugin di build-logic, Detekt, dan CI GitHub Actions sampai badge-nya hijau.

Cara membimbing yang saya mau:
1. Satu langkah per giliran. Tunggu saya konfirmasi selesai atau kirim error sebelum lanjut.
2. Setiap perintah atau file dijelaskan: apa fungsinya, kenapa perlu, dan apa yang harus saya perhatikan setelah menjalankannya.
3. Untuk konsep baru (misalnya convention plugin), jelaskan teorinya singkat dulu dengan bahasa sederhana, baru praktiknya.
4. Logika inti seperti kalkulasi harga, stock guard, pembayaran, dan printer queue jangan langsung dituliskan. Beri arahan dan test-nya dulu, biarkan saya yang menulis implementasinya, lalu review kode saya.
5. Jawab dalam bahasa Indonesia. Istilah teknis tetap dalam bahasa Inggris.
6. Jangan pakai tanda titik koma dan tanda pisah panjang di penjelasan.

Di akhir setiap milestone, buatkan ringkasan: apa yang selesai, link commit atau angka yang bisa saya laporkan sebagai bukti (status CI, persentase coverage), dan apa langkah milestone berikutnya.

HINDARI MELAKUKAN BUILD GRADLE DARI AGENT AI ! jika perlu langkah build gradle atau starting project atau apapun itu, kabari saja!