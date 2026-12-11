// 停車場計費系統 SDD 專題
// 對應規格：規則 R3；AC-2.1、AC-2.3

// 介面：Parker（停車身分）
// 意義：每台車進場時都有一種身分：臨停或月租會員。不同身分付的錢不同。
// 作用：ParkingLot 只透過 Parker 問「你是什麼身分」「這筆原價你實際要付多少」，
//       不必知道對方是臨停還是會員。臨停與會員沒有共同資料要繼承，只是都會回答這兩個問題，所以用介面。
public interface Parker {
    // getTypeName：回傳身分名稱，例如「臨停」或「月租會員」。
    String getTypeName();

    // applyDiscount：傳入原價，回傳實際要付的金額。
    int applyDiscount(int fee);
}
