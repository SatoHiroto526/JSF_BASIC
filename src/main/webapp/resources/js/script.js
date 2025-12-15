document.addEventListener("DOMContentLoaded", () => {
    const img = document.getElementById("img");

    // マウスが乗った時（ふわっと拡大）
    img.addEventListener("mouseenter", () => {
        img.style.transform = "scale(1.05) translateY(-5px)";
        img.style.transition = "transform 0.2s ease";
    });

    // マウスが離れた時（元に戻る）
    img.addEventListener("mouseleave", () => {
        img.style.transform = "scale(1) translateY(0)";
    });
});