# Bài Học: RecyclerView với Danh Sách Sản Phẩm

## Mô Tả Project
Ứng dụng Android hiển thị danh sách sản phẩm sử dụng **RecyclerView** với các thông tin:
- **Tên sản phẩm** (TextView)
- **Giá** (TextView)
- **Hình ảnh** (ImageView)
- **Mô tả ngắn** (TextView)

## Cấu Trúc Project

```
app/src/main/
├── java/com/example/recyclerview/
│   ├── MainActivity.java         # Activity chính
│   ├── Product.java             # Model class sản phẩm
│   └── ProductAdapter.java      # Adapter cho RecyclerView
└── res/
    ├── layout/
    │   ├── activity_main.xml    # Layout activity chính
    │   └── item_product.xml     # Layout cho mỗi item sản phẩm
    └── values/
        └── strings.xml          # Chuỗi ứng dụng
```

## Giải Thích Các Class Chính

### 1. Product.java - Model Class
- Lớp đại diện cho một sản phẩm
- Chứa thuộc tính: tên, giá, ID hình ảnh, mô tả
- Có getter/setter để truy cập dữ liệu

```java
Product product = new Product("iPhone 15", 25000000, R.drawable.ic_phone, "Điện thoại thông minh");
```

### 2. ProductAdapter.java - RecyclerView Adapter
- Kế thừa `RecyclerView.Adapter<ProductViewHolder>`
- **ProductViewHolder**: Lớp inner class chứa các View trong mỗi item
- **onCreateViewHolder()**: Tạo ViewHolder từ layout item_product.xml
- **onBindViewHolder()**: Gán dữ liệu Product vào các View
- **getItemCount()**: Trả về số lượng item

```java
public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
    Product product = productList.get(position);
    holder.productName.setText(product.getName());
    holder.productPrice.setText(String.format("Giá: %.0f₫", product.getPrice()));
    holder.productDescription.setText(product.getDescription());
    holder.productImage.setImageResource(product.getImageId());
}
```

### 3. MainActivity.java - Activity Chính
- Thiết lập RecyclerView với LinearLayoutManager
- Tạo danh sách sản phẩm mẫu
- Gắn Adapter vào RecyclerView

```java
recyclerView = findViewById(R.id.recyclerView);
recyclerView.setLayoutManager(new LinearLayoutManager(this));
adapter = new ProductAdapter(this, productList);
recyclerView.setAdapter(adapter);
```

## Layout Files

### activity_main.xml
- LinearLayout chứa tiêu đề và RecyclerView
- RecyclerView sẽ hiển thị danh sách sản phẩm

### item_product.xml
- LinearLayout ngang (horizontal) cho mỗi item
- Bao gồm:
  - **ImageView**: Hình ảnh sản phẩm (100x100 dp)
  - **LinearLayout**: Chứa thông tin sản phẩm
    - **product_name**: Tên sản phẩm (bold, 16sp)
    - **product_price**: Giá (màu đỏ, 14sp)
    - **product_description**: Mô tả (12sp, tối đa 2 dòng)

## Sự Kiện Click
Mỗi item có sự kiện click theo dõi. Khi click vào item, ứng dụng hiển thị Toast:

```java
holder.itemView.setOnClickListener(v -> {
    Toast.makeText(context, "Bạn đã chọn: " + product.getName(), Toast.LENGTH_SHORT).show();
});
```

## Dữ Liệu Mẫu
Ứng dụng tải 6 sản phẩm mẫu:
1. iPhone 15 - 25.000.000₫
2. Samsung Galaxy S24 - 22.000.000₫
3. Laptop Dell XPS - 35.000.000₫
4. Tai nghe Sony - 5.000.000₫
5. iPad Pro - 20.000.000₫
6. Apple Watch - 8.000.000₫

## Yêu Cầu Thêm Hình Ảnh
Bạn cần thêm hình ảnh vào thư mục `res/drawable/`:
- ic_phone.png
- ic_laptop.png
- ic_headphone.png
- ic_tablet.png
- ic_watch.png

Hoặc sửa ID hình ảnh trong `loadProducts()` tương ứng với hình ảnh của bạn.

## Các Dependencies Cần Thiết
```gradle
implementation "androidx.appcompat:appcompat:1.6.1"
implementation "androidx.recyclerview:recyclerview:1.3.0"
implementation "com.google.android.material:material:1.9.0"
```

## Cách Chạy Project
1. Mở project trong Android Studio
2. Đảm bảo có emulator hoặc device kết nối
3. Nhấn Run (Shift + F10)
4. Click vào các item sản phẩm để xem Toast message

## Tính Năng Có Thể Mở Rộng
- Thêm tìm kiếm sản phẩm
- Giỏ hàng
- Chi tiết sản phẩm (click để xem thêm)
- Animation khi scroll
- ViewPager để xem hình ảnh
- Filter theo giá
- Sort list (tên, giá)
