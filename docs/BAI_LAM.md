# Bai 2 - Hoan kho khi huy don

## Phan 1 - Phan tich

Neu khong co Transaction, thao tac cap nhat `Order.status = CANCELLED` va thao tac tang `Product.stock` khong con la mot khoi atomic. Khi buoc hoan kho bi loi, vi du `productId` bang `null` hoac san pham khong ton tai, lenh cap nhat trang thai don hang co the da duoc flush/commit rieng. Catch chi in loi nen khong co co che dua du lieu ve trang thai ban dau.

Thiet hai: he thong ghi nhan don da huy nhung kho khong duoc cong lai. Bao cao ton kho sai, san pham co the bi giu ao, mat co hoi ban hang va gay lech so lieu van hanh.

## Phan 2 - Thuc thi

Xem code trong `src/main/java/com/rikkei/ecommerce/service/OrderCancelService.java`.
