# -*- coding: utf-8 -*-
"""
SuppApp - Kapak Fotografi, Play Store Ikonu, ERD ve Akis Diyagrami Uretici
Gelistirici: Mustafa Kilic (KOU TBL223 Mobil Uygulama Gelistirme)

Kullanim:  python scripts/generate_visuals.py
Cikti   :  Ekran_Goruntuleri/ klasorune 4 adet PNG (Turkce karakter destekli Segoe UI fontuyla).
Gereksinim: Pillow  (pip install pillow)
"""
import os
from PIL import Image, ImageDraw, ImageFont, ImageFilter

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
OUT = os.path.join(ROOT, "Ekran_Goruntuleri")
os.makedirs(OUT, exist_ok=True)

FONT_REG = r"C:\Windows\Fonts\segoeui.ttf"
FONT_BOLD = r"C:\Windows\Fonts\segoeuib.ttf"


def font(size, bold=False):
    return ImageFont.truetype(FONT_BOLD if bold else FONT_REG, size)


def hex2rgb(h):
    h = h.lstrip("#")
    return tuple(int(h[i:i + 2], 16) for i in (0, 2, 4))


def lerp(a, b, t):
    return tuple(int(a[i] + (b[i] - a[i]) * t) for i in range(3))


def multi_stop(stops, t):
    """stops: [(pos, (r,g,b)), ...] ; t in 0..1"""
    for i in range(len(stops) - 1):
        p0, c0 = stops[i]
        p1, c1 = stops[i + 1]
        if t <= p1:
            return lerp(c0, c1, (t - p0) / max(p1 - p0, 1e-6))
    return stops[-1][1]


def diagonal_gradient(w, h, stops):
    """Sol-ust -> sag-alt diyagonal gradyan (satir satir hizli cizim)."""
    img = Image.new("RGB", (w, h))
    d = ImageDraw.Draw(img)
    total = w + h
    for k in range(total):
        col = multi_stop(stops, k / total)
        d.line([(k, 0), (k - h, h)], fill=col, width=2)
    return img


def rounded_mask(size, radius):
    m = Image.new("L", size, 0)
    ImageDraw.Draw(m).rounded_rectangle([0, 0, size[0] - 1, size[1] - 1], radius=radius, fill=255)
    return m


def text_center(d, xy, txt, f, fill):
    bbox = d.textbbox((0, 0), txt, font=f)
    d.text((xy[0] - (bbox[2] - bbox[0]) / 2, xy[1] - (bbox[3] - bbox[1]) / 2 - bbox[1]), txt, font=f, fill=fill)


# ---------------------------------------------------------------- LOGO
def draw_logo(img, cx, cy, s):
    """Beyaz sporcu shaker + zumrut yildirim logosu. s = olcek (yaricap)."""
    d = ImageDraw.Draw(img, "RGBA")
    # Parlak halka
    d.ellipse([cx - s * 1.05, cy - s * 1.05, cx + s * 1.05, cy + s * 1.05], outline=(255, 255, 255, 70), width=max(2, int(s * 0.04)))
    # Kapak (shaker ust)
    d.rounded_rectangle([cx - s * 0.42, cy - s * 0.92, cx + s * 0.42, cy - s * 0.72], radius=s * 0.08, fill=(255, 255, 255, 255))
    d.rounded_rectangle([cx - s * 0.30, cy - s * 1.04, cx + s * 0.30, cy - s * 0.90], radius=s * 0.07, fill=(226, 232, 240, 255))
    # Govde (trapez)
    body = [(cx - s * 0.46, cy - s * 0.70), (cx + s * 0.46, cy - s * 0.70), (cx + s * 0.36, cy + s * 0.90), (cx - s * 0.36, cy + s * 0.90)]
    d.polygon(body, fill=(255, 255, 255, 255))
    # Olcek cizgileri
    for i in range(1, 4):
        y = cy - s * 0.70 + i * s * 0.36
        d.line([(cx - s * 0.40 + i * s * 0.015, y), (cx - s * 0.24, y)], fill=(148, 163, 184, 255), width=max(2, int(s * 0.03)))
    # Zumrut yildirim
    bolt = [(cx + s * 0.10, cy - s * 0.62), (cx - s * 0.26, cy + s * 0.12), (cx - s * 0.02, cy + s * 0.12),
            (cx - s * 0.12, cy + s * 0.74), (cx + s * 0.26, cy - s * 0.10), (cx + s * 0.02, cy - s * 0.10)]
    d.polygon(bolt, fill=hex2rgb("#10B981") + (255,))
    d.line(bolt + [bolt[0]], fill=hex2rgb("#FBBF24") + (255,), width=max(2, int(s * 0.03)), joint="curve")


# ---------------------------------------------------------------- 1) KAPAK
def make_cover():
    W, H = 1280, 640
    stops = [(0.0, hex2rgb("#0F172A")), (0.45, hex2rgb("#1D4ED8")), (1.0, hex2rgb("#0D9488"))]
    img = diagonal_gradient(W, H, stops).convert("RGBA")

    # Atletik dekoratif halkalar / isik lekeleri
    ov = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    od = ImageDraw.Draw(ov)
    od.ellipse([820, -220, 1420, 380], fill=(16, 185, 129, 60))
    od.ellipse([-200, 380, 360, 940], fill=(37, 99, 235, 70))
    for r in (230, 300, 370):
        od.ellipse([1040 - r, 250 - r, 1040 + r, 250 + r], outline=(255, 255, 255, 28), width=3)
    ov = ov.filter(ImageFilter.GaussianBlur(2))
    img = Image.alpha_composite(img, ov)

    draw_logo(img, 1040, 245, 150)

    d = ImageDraw.Draw(img)
    d.text((70, 120), "SuppApp", font=font(112, True), fill=(255, 255, 255))
    # vurgu cizgisi
    d.rounded_rectangle([74, 262, 250, 270], radius=4, fill=hex2rgb("#10B981"))
    d.text((74, 292), "Bulut Tabanlı, Konum Duyarlı", font=font(38, True), fill=(219, 234, 254))
    d.text((74, 340), "Sporcu Takviye Gıdaları E-Ticaret Platformu", font=font(38), fill=(219, 234, 254))

    # Rozetler
    badges = ["Kotlin & Material 3", "Firebase Auth & Firestore", "Çift REST API", "GPS Haversine"]
    x, y = 74, 450
    f = font(24, True)
    # Yari saydam rozet zemini ayri katmanda cizilir, sonra yazi ustune basilir
    badge_layer = Image.new("RGBA", (W, H), (0, 0, 0, 0))
    bd = ImageDraw.Draw(badge_layer)
    pending = []
    for b in badges:
        tw = d.textbbox((0, 0), b, font=f)[2]
        w = tw + 40
        if x + w > W - 60:
            x = 74
            y += 62
        bd.rounded_rectangle([x, y, x + w, y + 48], radius=24, fill=(255, 255, 255, 38), outline=(255, 255, 255, 150), width=2)
        pending.append((x + 20, y + 6, b))
        x += w + 16
    img = Image.alpha_composite(img, badge_layer)
    d = ImageDraw.Draw(img)
    for tx, ty, tt in pending:
        d.text((tx, ty), tt, font=f, fill=(255, 255, 255))

    d.text((W - 60, H - 52), "Geliştirici: Mustafa Kılıç • KOÜ TBL223", font=font(26, True), fill=(255, 255, 255), anchor="ra")
    img.convert("RGB").save(os.path.join(OUT, "00_SuppApp_Kapak_Fotografi.png"), "PNG")


# ---------------------------------------------------------------- 2) IKON
def make_icon():
    S = 512
    stops = [(0.0, hex2rgb("#0F172A")), (0.5, hex2rgb("#1E3A8A")), (1.0, hex2rgb("#2563EB"))]
    bg = diagonal_gradient(S, S, stops).convert("RGBA")
    # Merkez isik halkasi
    glow = Image.new("RGBA", (S, S), (0, 0, 0, 0))
    ImageDraw.Draw(glow).ellipse([96, 96, 416, 416], fill=(96, 165, 250, 70))
    glow = glow.filter(ImageFilter.GaussianBlur(28))
    bg = Image.alpha_composite(bg, glow)
    draw_logo(bg, S // 2, S // 2 + 6, 150)
    out = Image.new("RGBA", (S, S), (0, 0, 0, 0))
    out.paste(bg, (0, 0), rounded_mask((S, S), 112))
    out.save(os.path.join(OUT, "00_SuppApp_PlayStore_Ikon_512.png"), "PNG")


# ---------------------------------------------------------------- 3) ERD
def table_box(d, x, y, w, title, color, rows):
    rh = 30
    hh = 44
    h = hh + rh * len(rows) + 8
    d.rounded_rectangle([x + 4, y + 5, x + w + 4, y + h + 5], radius=12, fill=(203, 213, 225))
    d.rounded_rectangle([x, y, x + w, y + h], radius=12, fill=(255, 255, 255), outline=color, width=3)
    d.rounded_rectangle([x, y, x + w, y + hh], radius=12, fill=color)
    d.rectangle([x, y + hh - 12, x + w, y + hh], fill=color)
    text_center(d, (x + w / 2, y + hh / 2), title, font(22, True), (255, 255, 255))
    for i, (key, name, typ) in enumerate(rows):
        ry = y + hh + 6 + i * rh
        if i % 2 == 0:
            d.rectangle([x + 3, ry, x + w - 3, ry + rh], fill=(241, 245, 249))
        if key:
            kc = hex2rgb("#DC2626") if key == "PK" else hex2rgb("#D97706")
            d.rounded_rectangle([x + 10, ry + 5, x + 46, ry + rh - 5], radius=6, fill=kc)
            text_center(d, (x + 28, ry + rh / 2), key, font(13, True), (255, 255, 255))
        d.text((x + 56, ry + 3), name, font=font(17, True), fill=hex2rgb("#0F172A"))
        d.text((x + w - 10, ry + 5), typ, font=font(15), fill=hex2rgb("#64748B"), anchor="ra")
    return (x, y, w, h)


def arrow(d, p1, p2, label, color=(51, 65, 85)):
    d.line([p1, p2], fill=color, width=3)
    # ok basi
    import math
    ang = math.atan2(p2[1] - p1[1], p2[0] - p1[0])
    for da in (2.7, -2.7):
        d.line([p2, (p2[0] + 16 * math.cos(ang + da), p2[1] + 16 * math.sin(ang + da))], fill=color, width=3)
    mx, my = (p1[0] + p2[0]) / 2, (p1[1] + p2[1]) / 2
    f = font(16, True)
    bb = d.textbbox((mx, my), label, font=f, anchor="mm")
    d.rounded_rectangle([bb[0] - 8, bb[1] - 4, bb[2] + 8, bb[3] + 4], radius=8, fill=(255, 255, 255), outline=color, width=2)
    d.text((mx, my), label, font=f, fill=color, anchor="mm")


def make_erd():
    W, H = 1400, 850
    img = Image.new("RGB", (W, H), hex2rgb("#F8FAFC"))
    d = ImageDraw.Draw(img)
    d.text((W / 2, 36), "SuppApp - Cloud Firestore NoSQL Varlık-İlişki Diyagramı (ERD)", font=font(30, True), fill=hex2rgb("#0F172A"), anchor="mm")
    d.text((W / 2, 70), "Kocaeli Üniversitesi • TBL223 Mobil Uygulama Geliştirme • Mustafa Kılıç", font=font(17), fill=hex2rgb("#64748B"), anchor="mm")

    users = table_box(d, 40, 100, 320, "USERS", hex2rgb("#2563EB"), [
        ("PK", "uid", "string"), ("", "name", "string"), ("", "email", "string"),
        ("", "role (admin|user)", "string"), ("", "isActive", "boolean"), ("", "createdAt", "long")])
    orders = table_box(d, 520, 100, 320, "ORDERS", hex2rgb("#7C3AED"), [
        ("PK", "id", "string"), ("FK", "userId", "string"), ("", "userName", "string"),
        ("", "totalPrice", "double"), ("", "status", "Bekliyor|Onaylandı"), ("", "orderDate", "long")])
    items = table_box(d, 1010, 100, 340, "ORDER_ITEMS", hex2rgb("#DB2777"), [
        ("FK", "orderId", "string"), ("FK", "productId", "string"), ("", "productName", "string"),
        ("", "flavor", "string"), ("", "variant", "string"), ("", "price", "double"), ("", "quantity", "int")])
    products = table_box(d, 1010, 430, 340, "PRODUCTS", hex2rgb("#0D9488"), [
        ("PK", "id", "string"), ("", "name", "string"), ("", "brand", "string"), ("", "category", "string"),
        ("", "totalPrice", "double"), ("", "imageUrl", "string"), ("", "nutritionFacts", "string"), ("", "flavors", "list")])
    variants = table_box(d, 520, 445, 340, "PRODUCT_VARIANTS", hex2rgb("#EA580C"), [
        ("PK", "name", "string"), ("FK", "productId", "string"), ("", "price", "double"),
        ("", "pricePerServing", "string"), ("", "imageUrl", "string"), ("", "flavorImages", "map"), ("", "galleryImages", "list")])
    stores = table_box(d, 40, 430, 340, "STORES", hex2rgb("#16A34A"), [
        ("PK", "id", "int"), ("", "name", "string"), ("", "city / district", "string"), ("", "latitude", "double"),
        ("", "longitude", "double"), ("", "phone", "string"), ("", "workingHours", "string"), ("", "distanceKm (Haversine)", "double")])

    arrow(d, (360, 200), (520, 200), "1 : N  verir")
    arrow(d, (840, 200), (1010, 200), "1 : N  içerir")
    arrow(d, (1180, 100 + 44 + 7 * 30 + 8), (1180, 430), "N : 1  referans")
    arrow(d, (1010, 580), (860, 580), "1 : N  varyant")

    # Aciklama kutusu
    d.rounded_rectangle([40, 745, 1360, 832], radius=14, fill=(255, 255, 255), outline=hex2rgb("#CBD5E1"), width=2)
    d.rounded_rectangle([56, 760, 92, 782], radius=6, fill=hex2rgb("#DC2626"))
    text_center(d, (74, 771), "PK", font(13, True), (255, 255, 255))
    d.text((102, 757), "Birincil Anahtar (Primary Key)", font=font(17), fill=hex2rgb("#0F172A"))
    d.rounded_rectangle([420, 760, 456, 782], radius=6, fill=hex2rgb("#D97706"))
    text_center(d, (438, 771), "FK", font(13, True), (255, 255, 255))
    d.text((466, 757), "Yabancı Anahtar (Foreign Key)", font=font(17), fill=hex2rgb("#0F172A"))
    d.text((56, 797), "Firestore koleksiyonları: users, products, orders, stores  •  Rol tabanlı erişim: role = admin | user  •  Hesap dondurma: isActive = false",
           font=font(16), fill=hex2rgb("#475569"))
    img.save(os.path.join(OUT, "09_Veritabani_ERD_Diyagrami.png"), "PNG")


# ---------------------------------------------------------------- 4) AKIS
def flow_box(d, cx, cy, w, h, txt, fill, outline, shape="rect", tcolor=(255, 255, 255), fs=19):
    x0, y0, x1, y1 = cx - w / 2, cy - h / 2, cx + w / 2, cy + h / 2
    if shape == "oval":
        d.ellipse([x0, y0, x1, y1], fill=fill, outline=outline, width=3)
    elif shape == "diamond":
        d.polygon([(cx, y0), (x1, cy), (cx, y1), (x0, cy)], fill=fill, outline=outline)
        d.line([(cx, y0), (x1, cy), (cx, y1), (x0, cy), (cx, y0)], fill=outline, width=3)
    else:
        d.rounded_rectangle([x0, y0, x1, y1], radius=12, fill=fill, outline=outline, width=3)
    lines = txt.split("\n")
    f = font(fs, True)
    lh = fs + 6
    top = cy - lh * len(lines) / 2 + lh / 2
    for i, ln in enumerate(lines):
        d.text((cx, top + i * lh), ln, font=f, fill=tcolor, anchor="mm")
    return (cx, cy, w, h)


def vline(d, p1, p2, label=None, color=(51, 65, 85)):
    import math
    d.line([p1, p2], fill=color, width=3)
    ang = math.atan2(p2[1] - p1[1], p2[0] - p1[0])
    for da in (2.7, -2.7):
        d.line([p2, (p2[0] + 14 * math.cos(ang + da), p2[1] + 14 * math.sin(ang + da))], fill=color, width=3)
    if label:
        mx, my = (p1[0] + p2[0]) / 2, (p1[1] + p2[1]) / 2
        f = font(15, True)
        bb = d.textbbox((mx, my), label, font=f, anchor="mm")
        d.rounded_rectangle([bb[0] - 6, bb[1] - 3, bb[2] + 6, bb[3] + 3], radius=6, fill=(255, 255, 255), outline=color, width=2)
        d.text((mx, my), label, font=f, fill=color, anchor="mm")


def make_flow():
    W, H = 1400, 900
    img = Image.new("RGB", (W, H), hex2rgb("#F8FAFC"))
    d = ImageDraw.Draw(img)
    d.text((W / 2, 34), "SuppApp - Sistem Akış Diyagramı (Flowchart)", font=font(30, True), fill=hex2rgb("#0F172A"), anchor="mm")
    d.text((W / 2, 66), "Kocaeli Üniversitesi • TBL223 Mobil Uygulama Geliştirme • Mustafa Kılıç", font=font(17), fill=hex2rgb("#64748B"), anchor="mm")

    BLUE, BLUE_D = hex2rgb("#2563EB"), hex2rgb("#1E3A8A")
    GREEN, GREEN_D = hex2rgb("#10B981"), hex2rgb("#047857")
    PURP, PURP_D = hex2rgb("#7C3AED"), hex2rgb("#5B21B6")
    AMB, AMB_D = hex2rgb("#F59E0B"), hex2rgb("#B45309")
    GRAY, GRAY_D = hex2rgb("#334155"), hex2rgb("#0F172A")
    RED, RED_D = hex2rgb("#DC2626"), hex2rgb("#991B1B")

    cx = W / 2
    flow_box(d, cx, 108, 220, 50, "BAŞLA", GRAY, GRAY_D, "oval")
    flow_box(d, cx, 188, 420, 64, "Giriş / Kayıt / Şifre Sıfırlama\n(Firebase Authentication)", BLUE, BLUE_D)
    flow_box(d, cx, 292, 340, 100, "Rol & isActive\nKontrolü\n(Cloud Firestore)", AMB, AMB_D, "diamond", tcolor=(15, 23, 42), fs=17)
    vline(d, (cx, 133), (cx, 156))
    vline(d, (cx, 220), (cx, 242))

    # Dondurulmus hesap
    flow_box(d, 1200, 292, 300, 64, "Hesap Dondurulmuş\nGiriş Engellenir (signOut)", RED, RED_D)
    vline(d, (cx + 170, 292), (1050, 292), "isActive = false")

    BOX_H, STEP, Y0 = 58, 74, 478

    # Musteri akisi
    flow_box(d, 330, 400, 400, 56, "MÜŞTERİ AKIŞI  (role = user)", GREEN, GREEN_D)
    vline(d, (cx - 100, 330), (400, 372), "user")
    cust = [
        "Vitrin: Türkçe Arama • Sırala • Filtrele\n• Grid / Liste Görünümü",
        "Ürün Detay: Boyut × Aroma Galerisi\n• Canlı USD Kuru (Frankfurter REST API)",
        "Mağazalar: GPS Sensörü + Haversine\n• Hava Durumu (Open-Meteo REST API)",
        "Sepet → Siparişi Tamamla\n(Firestore orders: Bekliyor)",
        "Profil: Bilgi/Şifre Güncelle • Sipariş Takibi\n• Hesabı Dondur",
    ]
    y = Y0
    prev = (330, 428)
    for c in cust:
        flow_box(d, 330, y, 480, BOX_H, c, hex2rgb("#ECFDF5"), GREEN_D, tcolor=hex2rgb("#064E3B"), fs=16)
        vline(d, prev, (330, y - BOX_H / 2))
        prev = (330, y + BOX_H / 2)
        y += STEP
    cust_bottom = prev[1]

    # Admin akisi
    flow_box(d, 1070, 400, 400, 56, "YÖNETİCİ AKIŞI  (role = admin)", PURP, PURP_D)
    vline(d, (cx + 100, 330), (1000, 372), "admin")
    adm = [
        "Ürün CRUD: Ekle • Güncelle (ad, açıklama,\nfiyat, stok, fotoğraf) • Satıştan Kaldır • Sil",
        "Kullanıcı Yönetimi (10+ kayıt):\nAd/E-posta Güncelle • Dondur • Sil",
        "Sipariş Onayı:\nBekliyor → Onaylandı",
    ]
    y = Y0
    prev = (1070, 428)
    for a in adm:
        flow_box(d, 1070, y, 480, BOX_H, a, hex2rgb("#F5F3FF"), PURP_D, tcolor=hex2rgb("#3B0764"), fs=16)
        vline(d, prev, (1070, y - BOX_H / 2))
        prev = (1070, y + BOX_H / 2)
        y += STEP
    adm_bottom = prev[1]

    # Bitis
    END_Y = 862
    flow_box(d, cx, END_Y, 220, 50, "BİTİŞ / Çıkış Yap", GRAY, GRAY_D, "oval")
    d.line([(330, cust_bottom), (330, END_Y)], fill=hex2rgb("#334155"), width=3)
    vline(d, (330, END_Y), (cx - 110, END_Y))
    d.line([(1070, adm_bottom), (1070, END_Y)], fill=hex2rgb("#334155"), width=3)
    vline(d, (1070, END_Y), (cx + 110, END_Y))

    img.save(os.path.join(OUT, "10_Sistem_Akis_Diyagrami.png"), "PNG")


if __name__ == "__main__":
    make_cover()
    make_icon()
    make_erd()
    make_flow()
    for f in sorted(os.listdir(OUT)):
        p = os.path.join(OUT, f)
        im = Image.open(p)
        print(f"{f}: {im.size[0]}x{im.size[1]}  {os.path.getsize(p) // 1024} KB")
