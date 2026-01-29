<%@ page contentType="text/html;charset=UTF-8" %>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>OnlyGal - Inicio</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>

<body>
<jsp:include page="views/partials/header.jsp" />
<div class="page-content">

    <div class="video-container" style="float: none; margin: 0px auto; visibility: visible; animation-name: fadeInUp;">
        <div class="video-overlay">
            <img style="height: 50%; width: 100%; justify-content: center" src="https://onlygal.es/wp-content/uploads/2024/02/viajera_3-964x542.jpg" alt="">
        </div>
    </div>

    <div class="content-center-container">
        <jsp:include page="views/MainElements/OnlygalCercle.jsp" />
    </div>
    <jsp:include page="views/MainElements/Cards.jsp" />


    <script>
        const slider = document.getElementById('swipe');
        let isDown = false;
        let startX;
        let scrollLeft;

        slider.addEventListener('mousedown', e => {
            isDown = true;
            slider.classList.add('active');
            startX = e.pageX - slider.offsetLeft;
            scrollLeft = slider.scrollLeft;
        });
        slider.addEventListener('mouseleave', () => isDown = false);
        slider.addEventListener('mouseup', () => isDown = false);
        slider.addEventListener('mousemove', e => {
            if (!isDown) return;
            e.preventDefault();
            const x = e.pageX - slider.offsetLeft;
            const walk = (x - startX) * 1.5;
            slider.scrollLeft = scrollLeft - walk;
        });
    </script>

    <jsp:include page="views/MainElements/BackendTestingButtons.jsp" />
</div>
</body>


</html>