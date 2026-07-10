<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="en">

<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Add User - Library Management</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css"
	rel="stylesheet">
<link
	href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&family=Playfair+Display:wght@400;500;600&display=swap"
	rel="stylesheet">

<!-- IMPORTANT -->
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/common.css">

<style>
.info-card {
	background: linear-gradient(135deg, rgba(52, 152, 219, .1) 0%,
		rgba(155, 89, 182, .1) 100%);
	border: 1px solid rgba(52, 152, 219, .2);
	border-radius: var(--border-radius);
	padding: 1.5rem;
	margin-bottom: 2rem;
}

.user-type-card {
	border: 2px solid #e9ecef;
	border-radius: var(--border-radius);
	padding: 1.5rem;
	margin-bottom: 1rem;
	cursor: pointer;
	transition: .3s;
	background: rgba(255, 255, 255, .8);
}

.user-type-card:hover {
	border-color: #1ABC9C;
	background: rgba(26, 188, 156, .05);
}
</style>

</head>

<body>

	<%@ include file="includes/header.jsp"%>

	<div class="container-fluid">

		<div class="row">

			<%@ include file="includes/sidebar.jsp"%>

			<main class="col-md-9 ms-sm-auto col-lg-10">

				<div class="page-header">
					<h1 class="h2">
						<i class="bi bi-person-plus me-2"></i> Add New User
					</h1>
				</div>

				<c:if test="${not empty errorMessage}">
					<div class="alert alert-danger">${errorMessage}</div>
				</c:if>

				<c:if test="${not empty SuccessMessage}">
					<div class="alert alert-success">${SuccessMessage}</div>
				</c:if>

				<div class="form-container">

					<form action="UserController" method="post">

						<input type="hidden" name="action" value="addUser">

						<div class="row">

							<div class="col-md-6">

								<div class="form-floating">

									<input type="text" class="form-control" id="firstName"
										name="firstName" placeholder="First Name" required> <label
										for="firstName"> <i class="bi bi-person me-2"></i>
										First Name
									</label>

								</div>

							</div>

							<div class="col-md-6">

								<div class="form-floating">

									<input type="text" class="form-control" id="lastName"
										name="lastName" placeholder="Last Name" required> <label
										for="lastName"> <i class="bi bi-person me-2"></i> Last
										Name
									</label>

								</div>

							</div>

						</div>

						<div class="row">

							<div class="col-md-6">

								<div class="form-floating">

									<input type="email" class="form-control" id="email"
										name="email" placeholder="Email" required> <label
										for="email"> <i class="bi bi-envelope me-2"></i> Email
										Address
									</label>

								</div>

							</div>

							<div class="col-md-6">

								<div class="form-floating">

									<input type="tel" class="form-control" id="phone" name="phone"
										placeholder="Phone" required> <label for="phone">
										<i class="bi bi-telephone me-2"></i> Phone Number
									</label>

								</div>

							</div>

						</div>

						<div class="form-floating">

							<textarea class="form-control" id="address" name="address"
								placeholder="Address" style="height: 120px"></textarea>

							<label for="address"> <i class="bi bi-geo-alt me-2"></i>
								Address
							</label>

						</div>

						<div class="form-actions">

							<button type="submit" class="btn-modern">

								<i class="bi bi-person-plus"></i> Create User

							</button>

						</div>

					</form>

				</div>

			</main>

		</div>

	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>