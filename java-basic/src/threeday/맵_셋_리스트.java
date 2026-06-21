package threeday;

public class 맵_셋_리스트 {
    public static void main(String[] args) {
        int[] a1 = new int[3];
        // a1라는 공간은 데이터가 1개만 있거나 아예 없어도 무조건 3칸을 유지해야 함
        // 배열은 크기를 못 바꾼다는 단점이 존재함
        // 상황에 따라 공간이 더 필요할 경우 array 배열 세팅을 해주어야 한다는 번거로움 존재
        // 그러다 보니 존재한 것이 Vector = 자동으로 커지는 배열 필요
        // Vector는 내부적으로 배열을 사용하지만, 꽉 차면 자동으로 더 큰 배열을 만들어서 데이터 옮겨주는 기능을 추가한 클래스 이름
        // ArrayList

        /*
        List 규칙만 만들어놓고
        배열처럼 빠르게 조회하고 싶으면 ArrayList
        삽입/삭제가 빈번하면 LinkedList

        List는 interface로 되어 있으며, 어떠한 내장기능이 있어야 한다는 요구사항만 작성
        Map과 Set 또한 Interface로 되어 있고,
        - 자바팀이 생각한 개념으로 각 명칭에 어떤 기능이 있어야 한다 와 같은 요구사항 작성
        - 그 요구사항을 바탕으로 이 기능을 썼을 때 기대하는 결과가 여러가지 존재하여 HashMap과 같은 클래스 생성
         */


    }
}
