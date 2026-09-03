<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<c:if test="${not empty param.lang}">
  <c:set var="lang" value="${param.lang}" scope="session" />
</c:if>
<c:set var="currentLang" value="${empty sessionScope.lang ? 'uz' : sessionScope.lang}" />
<fmt:setLocale value="${currentLang}" />
<fmt:bundle basename="messages">
<!DOCTYPE html>
<html lang="${currentLang}">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title><c:out value="${not empty clinicName ? clinicName : 'DentaLux'}" /> <fmt:message key="site.title.suffix" /></title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<header>
  <div class="container nav-wrap">
    <a href="${pageContext.request.contextPath}/" class="logo">
      <span class="logo-mark">🦷</span>
      <c:out value="${not empty clinicName ? clinicName : 'DentaLux'}" />
    </a>
    <div class="nav-actions">
      <div class="lang-switch">
        <a href="?lang=ru" class="${currentLang == 'ru' ? 'active' : ''}">RU</a>
        <a href="?lang=uz" class="${currentLang == 'uz' ? 'active' : ''}">UZ</a>
      </div>
    </div>
  </div>
</header>

<section class="section" id="success-page">
  <div class="container">
    <div class="success-card">
      <div class="check-big">✓</div>
      <h2><fmt:message key="form.success.title" /></h2>
      <p class="lead"><fmt:message key="form.success.desc" /></p>
      <a href="${pageContext.request.contextPath}/" class="btn btn-primary"><fmt:message key="btn.backHome" /></a>
    </div>
  </div>
</section>

<footer>
  <div class="container">
    <div class="footer-bottom">
      &copy; <c:out value="${not empty currentYear ? currentYear : '2026'}" />
      <c:out value="${not empty clinicName ? clinicName : 'DentaLux'}" />. <fmt:message key="footer.rights" />
    </div>
  </div>
</footer>

</body>
</html>
</fmt:bundle>
