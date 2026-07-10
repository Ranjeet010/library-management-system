<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="en">

<head>

<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Edit User - Library Management</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css"
	rel="stylesheet">
<link
	href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600&family=Playfair+Display:wght@400;500;600&display=swap"
	rel="stylesheet">

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/common.css">

</head>

<body>

	<%@ include file="includes/header.jsp"%>

	<div class="container-fluid">

		<div class="row">

			<%@ include file="includes/sidebar.jsp"%>

			<main class="col-md-9 ms-sm-auto col-lg-10">

				<div class="page-header">

					<h1 class="h2">

						<i class="bi bi-pencil-square me-2"></i> Edit User

					</h1>

				</div>

				<c:if test="${not empty errorMessage}">

					<div class="alert alert-danger">${errorMessage}</div>

				</c:if>

				<c:if test="${not empty successMessage}">

					<div class="alert alert-success">${successMessage}</div>

				</c:if>

				<div class="form-container">

					<form action="${pageContext.request.contextPath}/UserController"
						method="post">

						<input type="hidden" name="action" value="updateUser"> <input
							type="hidden" name="userId" value="${user.userId}">

						<div class="row">

							<div class="col-md-6">

								<div class="form-floating">

									<input type="text" class="form-control" id="firstName"
										name="firstName" value="${user.firstName}"
										placeholder="First Name" required> <label
										for="firstName"> <i class="bi bi-person me-2"></i>

										First Name

									</label>

								</div>

							</div>

							<div class="col-md-6">

								<div class="form-floating">

									<input type="text" class="form-control" id="lastName"
										name="lastName" value="${user.lastName}"
										placeholder="Last Name" required> <label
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
										name="email" value="${user.email}" placeholder="Email"
										required> <label for="email"> <i
										class="bi bi-envelope me-2"></i> Email Address

									</label>

								</div>

							</div>

							<div class="col-md-6">

								<div class="form-floating">

									<input type="text" class="form-control" id="phone" name="phone"
										value="${user.phoneNo}" placeholder="Phone Number" required>

									<label for="phone"> <i class="bi bi-telephone me-2"></i>

										Phone Number

									</label>

								</div>

							</div>

						</div>

						<div class="form-floating">

							<textarea class="form-control" id="address" name="address"
								placeholder="Address" style="height: 120px" required>${user.address}</textarea>

							<label for="address"> <i class="bi bi-geo-alt me-2"></i>

								Address

							</label>

						</div>

						<div class="row mt-3">

							<div class="col-md-6">

								<div class="form-floating">

									<select class="form-select" id="role" name="role">

										<option value="ADMIN"
											<c:if test="${user.role=='ADMIN'}">selected</c:if>>
											ADMIN</option>

										<option value="USER"
											<c:if test="${user.role=='USER'}">selected</c:if>>
											USER</option>

									</select> <label for="role"> <i class="bi bi-person-badge me-2"></i>

										User Role

									</label>

								</div>

							</div>

						</div>

						<div class="form-actions">

							<button type="submit" class="btn-modern">

								<i class="bi bi-pencil-square"></i> Update User

							</button>

							<a
								href="${pageContext.request.contextPath}/UserController?action=allUserList"
								class="btn btn-secondary ms-2"> Cancel </a>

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



