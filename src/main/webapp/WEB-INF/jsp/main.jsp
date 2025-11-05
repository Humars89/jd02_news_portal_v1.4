<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Новостной Портал</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <%@ include file="/WEB-INF/jspf/header.jspf" %>

    <main class="container mt-4">
        <h1 class="mb-4">Последние новости</h1>
        
        <c:if test="${not empty error}">
            <div class="alert alert-warning" role="alert">
                ${error}
            </div>
        </c:if>
        
        <c:choose>
            <c:when test="${not empty topNews && !empty topNews}">
                <div class="row">
                    <c:forEach var="news" items="${topNews}">
                        <div class="col-md-4 mb-4">
                            <div class="card">
                                <img src="https://via.placeholder.com/300x200?text=News+Image+${news.id}" class="card-img-top" alt="News Image ${news.id}">
                                <div class="card-body">
                                    <h5 class="card-title">${news.title}</h5>
                                    <p class="card-text">${news.brief}</p>
                                    <c:choose>
                                        <c:when test="${not empty sessionScope.auth}">
                                            <a href="${pageContext.request.contextPath}/NewsPortalController?command=page_view_news&id=${news.id}" class="btn btn-primary">Посмотреть всю новость</a>
                                        </c:when>
                                        <c:otherwise>
                                            <a href="${pageContext.request.contextPath}/NewsPortalController?command=page_auth&message=need_auth&redirect=page_view_news&id=${news.id}" class="btn btn-primary">Войти для просмотра</a>
                                        </c:otherwise>
                                    </c:choose>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </c:when>
            <c:otherwise>
                <div class="alert alert-info" role="alert">
                    <h5>Новостей пока нет</h5>
                    <p>В базе данных пока нет новостей. Добавьте новости для отображения на главной странице.</p>
                </div>
            </c:otherwise>
        </c:choose>

        <!-- Пагинация -->
        <c:if test="${not empty totalPages && totalPages > 0}">
            <c:if test="${totalPages > 1}">
                <nav aria-label="Пагинация новостей" class="mt-5 mb-3">
                    <ul class="pagination justify-content-center">
                        <li class="page-item ${currentPage == 1 ? 'disabled' : ''}">
                            <a class="page-link" href="${pageContext.request.contextPath}/NewsPortalController?command=page_main&page=${currentPage - 1}&size=${recordsPerPage}">&laquo;</a>
                        </li>
                        <c:forEach begin="1" end="${totalPages}" var="i">
                            <li class="page-item ${currentPage == i ? 'active' : ''}">
                                <a class="page-link" href="${pageContext.request.contextPath}/NewsPortalController?command=page_main&page=${i}&size=${recordsPerPage}">${i}</a>
                            </li>
                        </c:forEach>
                        <li class="page-item ${currentPage == totalPages ? 'disabled' : ''}">
                            <a class="page-link" href="${pageContext.request.contextPath}/NewsPortalController?command=page_main&page=${currentPage + 1}&size=${recordsPerPage}">&raquo;</a>
                        </li>
                    </ul>
                </nav>
            </c:if>
            <p class="text-center text-muted mb-4 mt-3">Страница ${currentPage} из ${totalPages}</p>
        </c:if>
    </main>

    <%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
