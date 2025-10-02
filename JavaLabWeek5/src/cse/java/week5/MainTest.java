// 2022136080 윤해인
// 자바프로그래밍
// week5 task04
// 2번. MainTest.java를 이용하여 하나의 메뉴 아이템의 주문 정보를
// 관리하는 OrderLine 클래스, 여러 항목의 주문 정보를 관리하는 Cart 클래스를 완성할 것.

package cse.java.week5;


class MenuItem {
    protected String name;
    protected int basePrice;

    public MenuItem(String name, int basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getName() { return name; }
    public int calcPrice() { return basePrice; }
}

class Coffee extends MenuItem {
    private int extraShot;
    private boolean iced;

    public Coffee(String name, int basePrice, int extraShot, boolean iced) {
        super(name, basePrice);
        this.extraShot = extraShot;
        this.iced = iced;
    }

    @Override
    public int calcPrice() {
        int price = basePrice + extraShot * 500;
        if (iced) price += 300;
        return price;
    }
}

// 하나의 메뉴 아이템의 주문 정보를 관리
class OrderLine {
    // TODO 1: 필드 선언
    private int quantity;      // TODO
    private MenuItem item;       // TODO

    // TODO 2: 생성자
    public OrderLine(MenuItem item, int quantity) {
        // TODO: 필드 초기화
        this.item = item;
        this.quantity = quantity;
    }

    // TODO 3: 라인 금액 계산
    public int calcLinePrice() {
        int price = 0;

        // TODO 주문 메뉴 아이템의 금액을 계산하여 price에 저장
        price = item.calcPrice() * getQuantity();
        return price;
    }

    // TODO 4: 영수증 한 줄 문자열 반환
    public String toReceiptLine() {
        // 예) "아메리카노 x 2 = 7000원"
        // TODO 위 예시와 같이 주문 정보를 나타내도록 문자열을 만들어 반환
        return item.getName() + 'x' + getQuantity() + '=' + calcLinePrice() +'원';
    }

    // TODO 5: getter 메소드
    public MenuItem getItem() {
        // TODO
        return item;
    }
    public int getQuantity() {
        // TODO
        return quantity;
    }
}

class Cart {
    // 장바구니 항목 배열
    private OrderLine[] lines = new OrderLine[5];
    // 장바구니 항목 개수
    private int count = 0;

    // TODO 1: 장바구니 담기
    public void addItem(MenuItem item, int quantity) {
        // TODO: 장바구니가 가득차지 않았으면 새 OrderLine 추가
        if (count < 5) {

            // TODO: OrderLine 객체를 생성하여 lines 배열의 원소로 할당
            lines[count] = new OrderLine(item, quantity);

            // TODO: 개수 1증가
            count += 1;
        }
        else {
            System.out.println("장바구니가 가득 차 추가할 수 없습니다.");
        }
    }

    // TODO 2: 주문 메뉴 아이템의 금액 총합 계산
    public int calcTotal() {
        int sum = 0;

        // TODO: for 반복문을 사용하여 장바구니에 담긴 모든 메뉴 아이템의 금액 합계를 계산하여 sum에 저장
        for (int i = 0; i < 5; i++) {
            sum += lines[i].calcLinePrice() ;
        }
        return sum;
    }

    // TODO 4: 장바구니 내역 출력
    public void printCart() {
        System.out.println("=== CART ===");

        if (count == 0) { // TODO: 주문 아이템이 하나도 없으면
            System.out.println("(비어 있음)");
        }
        else {
            // TODO: for 반복문을 이용하여 lines 배열에 담긴 모든 OrderLine의 영수증 한 줄 내역 출력
            for (int i = 0; i < 5; i++) {
                System.out.println(i + ") " + lines[i].toReceiptLine());
            }

            System.out.println("----------------");

            // TODO: 주문 금액 총합 출력
            System.out.print("총합은: " + calcTotal() + "원 입니다.");
            calcTotal();
        }
    }

    public OrderLine[] getLines() { return lines; }
}
