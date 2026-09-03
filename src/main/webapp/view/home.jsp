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
    <style>
      .phone-input-wrap{
        display:flex;align-items:center;gap:8px;
        padding:12px 14px;border-radius:10px;border:1.5px solid var(--gray-300);
        background:var(--blue-050);transition:var(--transition);
      }
      .phone-input-wrap:focus-within{border-color:var(--blue-500);background:#fff;}
      .phone-prefix{font-weight:600;color:var(--blue-900);flex-shrink:0;}
      .phone-input-wrap input{
        border:none;background:transparent;padding:0;flex:1;font-size:.95rem;font-family:inherit;
      }
      .phone-input-wrap input:focus{outline:none;}
      .field.invalid .phone-input-wrap{border-color:#d64545;}
    </style>
  </head>
  <body>

  <header>
    <div class="container nav-wrap">
      <a href="#home" class="logo">
        <span class="logo-mark">🦷</span>
        <c:out value="${not empty clinicName ? clinicName : 'DentaLux'}" />
      </a>
      <nav class="nav-links">
        <a href="#home"><fmt:message key="nav.home" /></a>
        <a href="#services"><fmt:message key="nav.services" /></a>
        <a href="#doctors"><fmt:message key="nav.doctors" /></a>
        <a href="#about"><fmt:message key="nav.about" /></a>
        <a href="#contacts"><fmt:message key="nav.contacts" /></a>
      </nav>
      <div class="nav-actions">
        <div class="lang-switch">
          <a href="?lang=ru" class="${currentLang == 'ru' ? 'active' : ''}">RU</a>
          <a href="?lang=uz" class="${currentLang == 'uz' ? 'active' : ''}">UZ</a>
        </div>
        <a href="#appointment" class="btn btn-primary"><fmt:message key="nav.book" /></a>
        <button class="burger" id="burgerBtn" aria-label="Menu">
          <span></span><span></span><span></span>
        </button>
      </div>
    </div>
    <div class="mobile-menu" id="mobileMenu">
      <a href="#home"><fmt:message key="nav.home" /></a>
      <a href="#services"><fmt:message key="nav.services" /></a>
      <a href="#doctors"><fmt:message key="nav.doctors" /></a>
      <a href="#about"><fmt:message key="nav.about" /></a>
      <a href="#contacts"><fmt:message key="nav.contacts" /></a>
      <div class="lang-switch">
        <a href="?lang=ru" class="${currentLang == 'ru' ? 'active' : ''}">RU</a>
        <a href="?lang=uz" class="${currentLang == 'uz' ? 'active' : ''}">UZ</a>
      </div>
      <a href="#appointment" class="btn btn-primary"><fmt:message key="nav.book" /></a>
    </div>
  </header>

  <section class="hero" id="home">
    <div class="container hero-grid">
      <div>
        <h1><fmt:message key="hero.title.pre" /> <span><fmt:message key="hero.title.highlight" /></span> <fmt:message key="hero.title.post" /></h1>
        <p><fmt:message key="hero.desc" /></p>
        <div class="hero-actions">
          <a href="#appointment" class="btn btn-primary"><fmt:message key="nav.book" /></a>
          <a href="#services" class="btn btn-outline"><fmt:message key="hero.btn.services" /></a>
        </div>
        <div class="hero-stats">
          <div class="hero-stat"><b><fmt:message key="hero.stat1.value" /></b><span><fmt:message key="hero.stat1.label" /></span></div>
          <div class="hero-stat"><b><fmt:message key="hero.stat2.value" /></b><span><fmt:message key="hero.stat2.label" /></span></div>
          <div class="hero-stat"><b><fmt:message key="hero.stat3.value" /></b><span><fmt:message key="hero.stat3.label" /></span></div>
        </div>
      </div>
      <div class="hero-visual">
        <div class="hero-badge">
          <div class="dot">✅</div>
          <div>
            <b style="display:block;font-weight:700;"><fmt:message key="hero.badge.title" /></b>
            <span style="font-size:.85rem;color:var(--gray-600);"><fmt:message key="hero.badge.desc" /></span>
          </div>
        </div>
      </div>
    </div>
  </section>

  <section class="section" id="advantages">
    <div class="container">
      <div class="section-head">
        <span class="eyebrow"><fmt:message key="adv.eyebrow" /></span>
        <h2><fmt:message key="adv.h2" /></h2>
        <p class="lead"><fmt:message key="adv.lead" /></p>
      </div>
      <div class="adv-grid">
        <div class="adv-card">
          <div class="adv-icon">⚙️</div>
          <h3><fmt:message key="adv1.title" /></h3>
          <p><fmt:message key="adv1.desc" /></p>
        </div>
        <div class="adv-card">
          <div class="adv-icon">🎓</div>
          <h3><fmt:message key="adv2.title" /></h3>
          <p><fmt:message key="adv2.desc" /></p>
        </div>
        <div class="adv-card">
          <div class="adv-icon">💉</div>
          <h3><fmt:message key="adv3.title" /></h3>
          <p><fmt:message key="adv3.desc" /></p>
        </div>
        <div class="adv-card">
          <div class="adv-icon">🤝</div>
          <h3><fmt:message key="adv4.title" /></h3>
          <p><fmt:message key="adv4.desc" /></p>
        </div>
      </div>
    </div>
  </section>

    <%-- ===================== SERVICES ===================== --%>
  <section class="section services-bg" id="services">
    <div class="container">
      <div class="section-head">
        <span class="eyebrow"><fmt:message key="services.eyebrow" /></span>
        <h2><fmt:message key="services.h2" /></h2>
        <p class="lead"><fmt:message key="services.lead" /></p>
      </div>

      <div class="services-grid">
        <c:forEach var="s" items="${servicesList}">
          <c:set var="serviceName" value="${currentLang == 'ru' ? s.name_ru : s.name_uz}" />
          <c:set var="serviceDesc" value="${currentLang == 'ru' ? s.description_ru : s.description_uz}" />
          <div class="service-card">
            <h3><c:out value="${serviceName}" /></h3>
            <p><c:out value="${serviceDesc}" /></p>
            <c:if test="${s.priceFrom > 0}">
            <span class="service-price">
              <fmt:formatNumber value="${s.priceFrom}" type="number" groupingUsed="true" /> <fmt:message key="currency.sum" />
            </span>
            </c:if>
            <a href="#appointment" class="btn btn-outline"><fmt:message key="btn.bookShort" /></a>
          </div>
        </c:forEach>
      </div>
    </div>
  </section>

    <%-- ===================== DOCTORS (с cache‑buster) ===================== --%>
  <section class="section" id="doctors">
    <div class="container">
      <div class="section-head">
        <span class="eyebrow"><fmt:message key="doctors.eyebrow" /></span>
        <h2><fmt:message key="doctors.h2" /></h2>
        <p class="lead"><fmt:message key="doctors.lead" /></p>
      </div>

      <div class="doctors-grid">
        <c:set var="cacheBuster" value="<%= System.currentTimeMillis() %>" />
        <c:forEach var="d" items="${doctorsList}">
          <c:set var="doctorName" value="${currentLang == 'ru' ? d.fullName_ru : d.fullName_uz}" />
          <c:set var="doctorSpec" value="${currentLang == 'ru' ? d.specialization_ru : d.specialization_uz}" />
          <c:set var="doctorPhoto" value="${(empty d.photoUrl or d.photoUrl == 'default') ? pageContext.request.contextPath.concat('/photo/defaultDoctorPhoto.png') : d.photoUrl}" />
          <div class="doctor-card">
            <div class="doctor-photo">
              <img src="${doctorPhoto}?v=${cacheBuster}" alt="${doctorName}" style="width:100%;height:100%;object-fit:cover;">
            </div>
            <div class="doctor-info">
              <h3><c:out value="${doctorName}" /></h3>
              <div class="spec"><c:out value="${doctorSpec}" /></div>
              <div class="exp"><fmt:message key="doctors.expLabel"><fmt:param value="${d.experienceYears}" /></fmt:message></div>
            </div>
          </div>
        </c:forEach>
      </div>
    </div>
  </section>

  <section class="section services-bg" id="about">
    <div class="container about-grid">
      <div class="about-photos">
        <div>🏥</div>
        <div>🦷</div>
        <div>😊</div>
      </div>
      <div class="about-text">
        <span class="eyebrow"><fmt:message key="about.eyebrow" /></span>
        <h2><fmt:message key="about.title"><fmt:param value="${not empty clinicName ? clinicName : 'DentaLux'}" /></fmt:message></h2>
        <p class="lead"><fmt:message key="about.lead" /></p>
        <ul class="about-list">
          <li><span class="check">✓</span><span><b><fmt:message key="about1.title" /></b> <fmt:message key="about1.desc" /></span></li>
          <li><span class="check">✓</span><span><b><fmt:message key="about2.title" /></b> <fmt:message key="about2.desc" /></span></li>
          <li><span class="check">✓</span><span><b><fmt:message key="about3.title" /></b> <fmt:message key="about3.desc" /></span></li>
        </ul>
      </div>
    </div>
  </section>

  <section class="section appt-bg" id="appointment">
    <div class="container">
      <div class="section-head">
        <span class="eyebrow"><fmt:message key="appt.eyebrow" /></span>
        <h2><fmt:message key="appt.h2" /></h2>
        <p class="lead"><fmt:message key="appt.lead" /></p>
      </div>

      <div class="appt-wrap">
        <div class="appt-info-card">
          <h3><fmt:message key="appt.info.title" /></h3>
          <div class="appt-info-row">
            <span>1️⃣</span>
            <span><b><fmt:message key="appt.step1.title" /></b><fmt:message key="appt.step1.desc" /></span>
          </div>
          <div class="appt-info-row">
            <span>2️⃣</span>
            <span><b><fmt:message key="appt.step2.title" /></b><fmt:message key="appt.step2.desc" /></span>
          </div>
          <div class="appt-info-row">
            <span>3️⃣</span>
            <span><b><fmt:message key="appt.step3.title" /></b><fmt:message key="appt.step3.desc" /></span>
          </div>
          <div class="appt-info-row">
            <span>📞</span>
            <span><b><fmt:message key="appt.callUs" /></b><fmt:message key="default.phone" var="defPhoneAppt" /><c:out value="${not empty clinicPhone ? clinicPhone : defPhoneAppt}" /></span>
          </div>
        </div>

        <div>
          <form id="appointmentForm" action="${pageContext.request.contextPath}/appointment" method="post" novalidate>

            <div class="form-row">
              <div class="field" id="field-fullName">
                <label for="fullName"><fmt:message key="form.label.fullName" /></label>
                <input type="text" id="fullName" name="fullName"
                       value="${not empty formData.fullName ? formData.fullName : ''}" placeholder="<fmt:message key="form.placeholder.fullName" />">
                <span class="error-msg"><c:out value="${formErrors.fullName}" default="${errFullName}" /><fmt:message key="form.error.fullName" var="errFullNameTxt" /><c:if test="${empty formErrors.fullName}">${errFullNameTxt}</c:if></span>
              </div>
              <div class="field" id="field-phone">
                <label for="phoneDisplay"><fmt:message key="form.label.phone" /></label>
                <div class="phone-input-wrap">
                  <span class="phone-prefix">+998</span>
                  <input type="tel" id="phoneDisplay" inputmode="numeric" autocomplete="off"
                         maxlength="14" placeholder="(90) 123-45-67">
                </div>
                <input type="hidden" id="phone" name="phone"
                       value="${not empty formData.phone ? formData.phone : ''}">
                <span class="error-msg"><fmt:message key="form.error.phone" var="errPhoneTxt" /><c:out value="${not empty formErrors.phone ? formErrors.phone : errPhoneTxt}" /></span>
              </div>
            </div>

            <div class="field" id="field-dentalService">
              <label for="dentalService"><fmt:message key="form.label.dentalService" /></label>
              <select id="dentalService" name="dentalService">
                <option value=""><fmt:message key="form.placeholder.dentalService" /></option>
                <c:forEach var="s" items="${servicesList}">
                  <c:set var="optName" value="${currentLang == 'ru' ? s.name_ru : s.name_uz}" />
                  <option value="${s.name_uz}" ${formData.dentalService == s.name_uz ? 'selected' : ''}><c:out value="${optName}" /></option>
                </c:forEach>
              </select>
              <span class="error-msg"><fmt:message key="form.error.dentalService" var="errServiceTxt" /><c:out value="${not empty formErrors.dentalService ? formErrors.dentalService : errServiceTxt}" /></span>
            </div>

            <div class="field" id="field-comment">
              <label for="comment"><fmt:message key="form.label.comment" /></label>
              <textarea id="comment" name="comment" placeholder="<fmt:message key="form.placeholder.comment" />">${formData.comment}</textarea>
            </div>

            <button type="submit" class="btn btn-primary"><fmt:message key="form.btn.submit" /></button>
          </form>
        </div>
      </div>
    </div>
  </section>

  <section class="section" id="contacts">
    <div class="container">
      <div class="section-head">
        <span class="eyebrow"><fmt:message key="contacts.eyebrow" /></span>
        <h2><fmt:message key="contacts.h2" /></h2>
      </div>
      <div class="contacts-grid">
        <div>
          <div class="contact-item">
            <div class="contact-icon">📍</div>
            <div><h4><fmt:message key="contacts.address.label" /></h4>
              <p><fmt:message key="default.address" var="defAddr" /><c:out value="${not empty clinicAddress ? clinicAddress : defAddr}" /></p></div>
          </div>
          <div class="contact-item">
            <div class="contact-icon">📞</div>
            <div><h4><fmt:message key="contacts.phone.label" /></h4>
              <p><fmt:message key="default.phone" var="defPhone" /><c:out value="${not empty clinicPhone ? clinicPhone : defPhone}" /></p></div>
          </div>
          <div class="contact-item">
            <div class="contact-icon">🕒</div>
            <div><h4><fmt:message key="contacts.hours.label" /></h4>
              <p><fmt:message key="default.hours" var="defHours" /><c:out value="${not empty clinicHours ? clinicHours : defHours}" /></p></div>
          </div>
          <div class="social-row">
            <a href="${not empty clinicTelegram ? clinicTelegram : '#'}" target="_blank" rel="noopener" aria-label="Telegram">
              <svg viewBox="0 0 240 240" width="20" height="20"><path fill="currentColor" d="M120,0C53.7,0,0,53.7,0,120s53.7,120,120,120s120-53.7,120-120S186.3,0,120,0z M177.3,80.5l-19.9,93.8 c-1.5,6.7-5.4,8.3-11,5.2l-30.4-22.4l-14.7,14.1c-1.6,1.6-3,3-6.2,3l2.2-31.3l57-51.5c2.5-2.2-0.5-3.4-3.8-1.3l-70.4,44.3 l-30.3-9.5c-6.6-2.1-6.7-6.6,1.4-9.7l118.5-45.7C172.7,66.2,178.5,70.2,177.3,80.5z"/></svg>
            </a>
            <a href="${not empty clinicInstagram ? clinicInstagram : '#'}" target="_blank" rel="noopener" aria-label="Instagram">
              <svg viewBox="0 0 24 24" width="20" height="20" fill="none" stroke="currentColor" stroke-width="1.8"><rect x="3.5" y="3.5" width="17" height="17" rx="5"/><circle cx="12" cy="12" r="4.2"/><circle cx="17.2" cy="6.8" r="1.1" fill="currentColor" stroke="none"/></svg>
            </a>
          </div>
        </div>
        <iframe class="map-frame"
                src="${not empty clinicMapEmbedUrl ? clinicMapEmbedUrl : 'https://www.google.com/maps/embed?pb=!1m14!1m8!1m3!1d23979.589175824753!2d69.3027013!3d41.2991026!3m2!1i1024!2i768!4f13.1!3m3!1m2!1s0x38aef50eb05f7557%3A0xd1af3ccd8a800427!2z0J_QsNGA0LogwqvQkNGI0YXQsNCx0LDQtMK7!5e0!3m2!1sru!2s!4v1787402541628!5m2!1sru!2s'}"
                loading="lazy"></iframe>
      </div>
    </div>
  </section>

  <footer>
    <div class="container">
      <div class="footer-grid">
        <div>
          <a href="#home" class="logo">
            <span class="logo-mark">🦷</span><c:out value="${not empty clinicName ? clinicName : 'DentaLux'}" />
          </a>
          <p class="about-mini"><fmt:message key="footer.about" /></p>
        </div>
        <div>
          <h4><fmt:message key="footer.nav" /></h4>
          <ul>
            <li><a href="#home"><fmt:message key="nav.home" /></a></li>
            <li><a href="#services"><fmt:message key="nav.services" /></a></li>
            <li><a href="#doctors"><fmt:message key="nav.doctors" /></a></li>
            <li><a href="#about"><fmt:message key="nav.about" /></a></li>
          </ul>
        </div>
        <div>
          <h4><fmt:message key="footer.contacts" /></h4>
          <ul>
            <li><fmt:message key="default.address" var="defAddr2" /><c:out value="${not empty clinicAddress ? clinicAddress : defAddr2}" /></li>
            <li><fmt:message key="default.phone" var="defPhone2" /><c:out value="${not empty clinicPhone ? clinicPhone : defPhone2}" /></li>
            <li><fmt:message key="default.hours" var="defHours2" /><c:out value="${not empty clinicHours ? clinicHours : defHours2}" /></li>
          </ul>
        </div>
        <div>
          <h4><fmt:message key="footer.social" /></h4>
          <div class="social-row">
            <a href="${not empty clinicTelegram ? clinicTelegram : '#'}" target="_blank" rel="noopener" aria-label="Telegram">
              <svg viewBox="0 0 240 240" width="20" height="20"><path fill="currentColor" d="M120,0C53.7,0,0,53.7,0,120s53.7,120,120,120s120-53.7,120-120S186.3,0,120,0z M177.3,80.5l-19.9,93.8 c-1.5,6.7-5.4,8.3-11,5.2l-30.4-22.4l-14.7,14.1c-1.6,1.6-3,3-6.2,3l2.2-31.3l57-51.5c2.5-2.2-0.5-3.4-3.8-1.3l-70.4,44.3 l-30.3-9.5c-6.6-2.1-6.7-6.6,1.4-9.7l118.5-45.7C172.7,66.2,178.5,70.2,177.3,80.5z"/></svg>
            </a>
            <a href="${not empty clinicInstagram ? clinicInstagram : '#'}" target="_blank" rel="noopener" aria-label="Instagram">
              <svg viewBox="0 0 24 24" width="20" height="20" fill="none" stroke="currentColor" stroke-width="1.8"><rect x="3.5" y="3.5" width="17" height="17" rx="5"/><circle cx="12" cy="12" r="4.2"/><circle cx="17.2" cy="6.8" r="1.1" fill="currentColor" stroke="none"/></svg>
            </a>
          </div>
        </div>
      </div>
      <div class="footer-bottom">
        &copy; <c:out value="${not empty currentYear ? currentYear : '2026'}" />
        <c:out value="${not empty clinicName ? clinicName : 'DentaLux'}" />. <fmt:message key="footer.rights" />
      </div>
    </div>
  </footer>

  <script>
    var burger = document.getElementById('burgerBtn');
    var mobileMenu = document.getElementById('mobileMenu');
    burger.addEventListener('click', function(){
      mobileMenu.classList.toggle('open');
    });
    mobileMenu.querySelectorAll('a').forEach(function(a){
      a.addEventListener('click', function(){ mobileMenu.classList.remove('open'); });
    });

    var form = document.getElementById('appointmentForm');

    function setError(fieldId, hasError){
      var el = document.getElementById('field-' + fieldId);
      if(!el) return;
      el.classList.toggle('invalid', hasError);
    }

    var phoneDisplay = document.getElementById('phoneDisplay');
    var phoneHidden = document.getElementById('phone');
    var operatorCodes = ['33','50','55','77','88','90','91','93','94','95','97','98','99'];

    function formatPhoneDigits(digits){
      var code = digits.slice(0, 2);
      var part1 = digits.slice(2, 5);
      var part2 = digits.slice(5, 7);
      var part3 = digits.slice(7, 9);
      var out = '';
      if(code) out += '(' + code + (code.length === 2 ? ')' : '');
      if(part1) out += (code.length === 2 ? ' ' : '') + part1;
      if(part2) out += '-' + part2;
      if(part3) out += '-' + part3;
      return out;
    }

    function syncPhoneFromDisplay(){
      var digits = phoneDisplay.value.replace(/\D/g, '').slice(0, 9);
      phoneDisplay.value = formatPhoneDigits(digits);
      phoneHidden.value = digits ? '+998' + digits : '';
    }

    if(phoneDisplay){
      phoneDisplay.addEventListener('input', syncPhoneFromDisplay);

      var initialDigits = (phoneHidden.value || '').replace(/^\+?998/, '').replace(/\D/g, '').slice(0, 9);
      if(initialDigits){
        phoneDisplay.value = formatPhoneDigits(initialDigits);
        phoneHidden.value = '+998' + initialDigits;
      }
    }

    form.addEventListener('submit', function(e){
      var fullName = document.getElementById('fullName').value.trim();
      var phone = phoneHidden.value.trim();
      var dentalService = document.getElementById('dentalService').value;

      var phoneRe = new RegExp('^\\+998(' + operatorCodes.join('|') + ')\\d{7}$');

      var nameValid = fullName.length >= 2;
      var phoneValid = phoneRe.test(phone);
      var serviceValid = dentalService !== '';

      setError('fullName', !nameValid);
      setError('phone', !phoneValid);
      setError('dentalService', !serviceValid);

      if(!(nameValid && phoneValid && serviceValid)){
        e.preventDefault();
        return;
      }

    });
  </script>

  </body>
  </html>
</fmt:bundle>