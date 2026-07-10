<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<nav id="sidebarMenu"
	class="col-md-3 col-lg-2 d-md-block sidebar collapse">

	<div class="position-sticky sidebar-sticky">

		<ul class="nav flex-column">

			<!-- Dashboard -->
			<li class="nav-item"><a class="nav-link active"
				href="${pageContext.request.contextPath}/DashboardController?action=dashboard">

					<i class="bi bi-speedometer2"></i> Dashboard

			</a></li>

			<!-- Assign Book -->
			<li class="nav-item"><a class="nav-link"
				href="${pageContext.request.contextPath}/AssignBookController?action=showAssignBook">

					<i class="bi bi-arrow-right-circle"></i> Assign Book

			</a></li>

			<!-- Return Book -->
			<li class="nav-item"><a class="nav-link"
				href="${pageContext.request.contextPath}/AssignBookController?action=issuedBookList">

					<i class="bi bi-arrow-left-circle"></i> Return Book

			</a></li>

			<!-- Books -->
			<li class="nav-item"><a class="nav-link"
				href="${pageContext.request.contextPath}/BookController?action=allBookList">

					<i class="bi bi-book"></i> Books

			</a></li>

			<!-- Add Book -->
			<li class="nav-item"><a class="nav-link"
				href="${pageContext.request.contextPath}/BookController?action=showAddBook">

					<i class="bi bi-plus-circle"></i> Add Book

			</a></li>

			<!-- Users -->
			<li class="nav-item"><a class="nav-link"
				href="${pageContext.request.contextPath}/UserController?action=allUserList">

					<i class="bi bi-people"></i> Users

			</a></li>

			<!-- Add User -->
			<li class="nav-item"><a class="nav-link"
				href="${pageContext.request.contextPath}/UserController?action=showAddUser">

					<i class="bi bi-person-plus"></i> Add User

			</a></li>

		</ul>

	</div>

</nav>