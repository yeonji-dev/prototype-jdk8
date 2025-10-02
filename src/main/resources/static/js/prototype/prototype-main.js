$(document).ready(function () {
    const items = document.querySelectorAll(".info-item");
    let index = 0;

    function showNextInfo() {
        if (index > 0) {
            items[index - 1].style.display = "none"; // 이전 정보 숨기기
        }
        if (index < items.length) {
            items[index].style.display = "block"; // 현재 정보 표시
            index++;
        } else {
            items[index - 1].style.display = "none"; // 마지막 요소 숨기기
            index = 0; // 다시 처음으로
            items[index].style.display = "block";
            index++;
        }

        setTimeout(showNextInfo, 2000); // 2초 후 다음 정보 표시
    }

    // 모든 요소 숨기기 후 시작
    items.forEach(item => item.style.display = "none");
    showNextInfo();
});
