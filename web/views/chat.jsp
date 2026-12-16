<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@taglib uri="jakarta.tags.core" prefix="c" %>
<%@taglib uri="jakarta.tags.functions" prefix="fn" %>
<jsp:include page="../inc/header.jsp" />
<jsp:include page="../inc/navbar.jsp" />
<section class="py-5">
    <div class="container">
        <div class="row justify-content-center">
            <div class="col-lg-8">
                <div class="card chat-card">
                    <div class="chat-head d-flex justify-content-between align-items-center">
                        <div>
                            <h5>${fn:escapeXml(partner.name)}</h5>
                            <small>
                                <c:choose>
                                    <c:when test="${isAdmin}">Khách hàng của Ăn Khuya</c:when>
                                    <c:otherwise>Quán Ăn Khuya &bull; mở cửa 21:00 &ndash; 03:00</c:otherwise>
                                </c:choose>
                            </small>
                        </div>
                        <c:if test="${isAdmin}">
                            <a href="chat" class="btn btn-sm btn-light">Về hộp thư</a>
                        </c:if>
                    </div>

                    <div id="chatBox" class="chat-box">
                        <c:if test="${empty messages}">
                            <div id="chatEmpty" class="text-center text-muted my-auto">
                                Chưa có tin nhắn nào. Hãy gửi lời chào đầu tiên nhé!
                            </div>
                        </c:if>
                        <c:forEach items="${messages}" var="msg">
                            <div class="chat-row ${msg.senderId == myId ? 'mine' : 'theirs'}" data-id="${msg.id}">
                                <div class="chat-bubble">${fn:escapeXml(msg.content)}<span class="chat-time">${msg.createdAt}</span></div>
                            </div>
                        </c:forEach>
                    </div>

                    <form id="chatForm" class="chat-form" autocomplete="off">
                        <input id="chatInput" type="text" class="form-control" maxlength="1000"
                               placeholder="Nhập tin nhắn..." aria-label="Nhập tin nhắn"/>
                        <button type="submit" class="btn btn-accent">Gửi</button>
                    </form>
                    <p id="chatError" class="text-danger small px-3 pb-2 mb-0" style="display:none">
                        Không gửi được tin nhắn. Thường là do database chưa có bảng
                        <strong>messages</strong> (chưa chạy đoạn SQL tạo bảng, hoặc chưa
                        import lại database.sql), hoặc Tomcat chưa được Clean and Build lại.
                    </p>
                </div>
                <p class="text-muted small mt-2 mb-0">
                    Tin nhắn mới tự hiện sau vài giây, không cần tải lại trang.
                </p>
            </div>
        </div>
    </div>
</section>
<script>
    var partnerId = ${partner.id};
    var myId = ${myId};
    var chatBox = document.getElementById('chatBox');
    var chatForm = document.getElementById('chatForm');
    var chatInput = document.getElementById('chatInput');
    var shownIds = {};
    var lastId = 0;

    // Ghi nho cac tin da hien san tren trang de khong hien trung khi poll
    chatBox.querySelectorAll('.chat-row').forEach(function (row) {
        var id = parseInt(row.getAttribute('data-id'), 10);
        shownIds[id] = true;
        if (id > lastId) lastId = id;
    });

    function scrollToBottom() {
        chatBox.scrollTop = chatBox.scrollHeight;
    }

    function appendMessage(msg) {
        if (shownIds[msg.id]) return;
        shownIds[msg.id] = true;
        if (msg.id > lastId) lastId = msg.id;
        var empty = document.getElementById('chatEmpty');
        if (empty) empty.remove();

        var row = document.createElement('div');
        row.className = 'chat-row ' + (msg.senderId === myId ? 'mine' : 'theirs');
        row.setAttribute('data-id', msg.id);

        var bubble = document.createElement('div');
        bubble.className = 'chat-bubble';
        bubble.textContent = msg.content;

        var time = document.createElement('span');
        time.className = 'chat-time';
        time.textContent = msg.time;
        bubble.appendChild(time);

        row.appendChild(bubble);
        chatBox.appendChild(row);
        scrollToBottom();
    }

    function pollNewMessages() {
        fetch('chat/messages?with=' + partnerId + '&after=' + lastId)
            .then(function (res) { return res.ok ? res.json() : []; })
            .then(function (list) { list.forEach(appendMessage); })
            .catch(function () { /* mat mang tam thoi, lan poll sau thu lai */ });
    }

    chatForm.addEventListener('submit', function (e) {
        e.preventDefault();
        var content = chatInput.value.trim();
        if (!content) return;
        chatInput.value = '';
        document.getElementById('chatError').style.display = 'none';
        fetch('chat/send', {
            method: 'POST',
            headers: {'Content-Type': 'application/x-www-form-urlencoded;charset=UTF-8'},
            body: new URLSearchParams({with: partnerId, content: content})
        })
            .then(function (res) { return res.ok ? res.json() : null; })
            .then(function (msg) {
                if (msg) {
                    appendMessage(msg);
                } else {
                    chatInput.value = content;
                    document.getElementById('chatError').style.display = 'block';
                }
            })
            .catch(function () {
                chatInput.value = content;
                document.getElementById('chatError').style.display = 'block';
            });
        chatInput.focus();
    });

    scrollToBottom();
    setInterval(pollNewMessages, 3000);
</script>
<jsp:include page="../inc/footer.jsp" />
