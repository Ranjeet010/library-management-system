<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html lang="en">

<head>

<meta charset="UTF-8">

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Dashboard - Library Management System</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">

<link
	href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&display=swap"
	rel="stylesheet">

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/css/common.css">

</head>

<body>

	<%@ include file="includes/header.jsp"%>

	<div class="container-fluid">

		<div class="row">

			<%@ include file="includes/sidebar.jsp"%>

			<main class="col-md-9 ms-sm-auto col-lg-10 px-md-4">

				<div class="page-header mt-4">

					<h2>

						<i class="bi bi-speedometer2"></i> Dashboard

					</h2>

				</div>

				<!-- Statistics Cards -->

				<div class="row mt-4">

					<div class="col-md-3">

						<div class="card text-white bg-primary mb-3">

							<div class="card-body">

								<h5>Total Books</h5>

								<h2>${dashboard.totalBooks}</h2>

							</div>

						</div>

					</div>

					<div class="col-md-3">

						<div class="card text-white bg-warning mb-3">

							<div class="card-body">

								<h5>Books Issued</h5>

								<h2>${dashboard.issuedBooks}</h2>

							</div>

						</div>

					</div>

					<div class="col-md-3">

						<div class="card text-white bg-success mb-3">

							<div class="card-body">

								<h5>Available Books</h5>

								<h2>${dashboard.availableBooks}</h2>

							</div>

						</div>

					</div>

					<div class="col-md-3">

						<div class="card text-white bg-info mb-3">

							<div class="card-body">

								<h5>Total Users</h5>

								<h2>${dashboard.totalUsers}</h2>

							</div>

						</div>

					</div>

				</div>

				<!-- Overdue -->

				<div class="row">

					<div class="col-md-3">

						<div class="card text-white bg-danger mb-4">

							<div class="card-body">

								<h5>Overdue Books</h5>

								<h2>${dashboard.overdueBooks}</h2>

							</div>

						</div>

					</div>

				</div>

				<!-- Recently Issued Books -->

				<div class="card">

					<div class="card-header">

						<h4>

							<i class="bi bi-book"></i> Recently Issued Books

						</h4>

					</div>

					<div class="card-body">

						<div class="table-responsive">

							<table class="table table-bordered table-hover">

								<thead class="table-dark">

									<tr>

										<th>#</th>

										<th>Book Title</th>

										<th>Author</th>

										<th>Category</th>

										<th>ISBN</th>

										<th>User</th>

										<th>Issue Date</th>

										<th>Due Date</th>

										<th>Status</th>

									</tr>

								</thead>

								<tbody>

									<c:choose>

										<c:when test="${not empty issuedBookList}">

											<c:forEach items="${issuedBookList}" var="book"
												varStatus="status">

												<tr>

													<td>${status.count}</td>

													<td>${book.bookTitle}</td>

													<td>${book.author}</td>

													<td>${book.category}</td>

													<td>${book.isbn}</td>

													<td>${book.userName}</td>

													<td>${book.issueDate}</td>

													<td>${book.dueDate}</td>

													<td><span class="badge bg-success">

															${book.status} </span></td>

												</tr>

											</c:forEach>

										</c:when>

										<c:otherwise>

											<tr>

												<td colspan="9" class="text-center">No Issued Books
													Found</td>

											</tr>

										</c:otherwise>

									</c:choose>

								</tbody>

							</table>

						</div>

					</div>

				</div>

			</main>

		</div>

	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>

</html>