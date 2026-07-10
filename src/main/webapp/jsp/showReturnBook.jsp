<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="en">

<head>

<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Return Book - Library Management</title>

<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css"
	rel="stylesheet">
<link
	href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&family=Playfair+Display:wght@400;500;600&display=swap"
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
						<i class="bi bi-arrow-return-left me-2"></i> Return Book
					</h1>

				</div>

				<c:if test="${not empty errorMessage}">
					<div class="alert alert-danger">${errorMessage}</div>
				</c:if>

				<c:if test="${not empty SuccessMessage}">
					<div class="alert alert-success">${SuccessMessage}</div>
				</c:if>

				<div class="form-container">

					<form action="AssignBookController" method="post">

						<input type="hidden" name="action" value="returnBook"> <input
							type="hidden" name="issueId" value="${assignBook.issueId}">

						<input type="hidden" name="bookId" value="${assignBook.bookId}">

						<input type="hidden" name="userId" value="${assignBook.userId}">

						<div class="row">

							<div class="col-md-6">

								<div class="form-floating">

									<input type="text" class="form-control"
										value="${assignBook.bookTitle}" readonly> <label>Book
										Title</label>

								</div>

							</div>

							<div class="col-md-6">

								<div class="form-floating">

									<input type="text" class="form-control"
										value="${assignBook.author}" readonly> <label>Author</label>

								</div>

							</div>

						</div>

						<div class="row">

							<div class="col-md-6">

								<div class="form-floating">

									<input type="text" class="form-control"
										value="${assignBook.isbn}" readonly> <label>ISBN</label>

								</div>

							</div>

							<div class="col-md-6">

								<div class="form-floating">

									<input type="text" class="form-control"
										value="${assignBook.category}" readonly> <label>Category</label>

								</div>

							</div>

						</div>

						<hr>

						<div class="row">

							<div class="col-md-6">

								<div class="form-floating">

									<input type="text" class="form-control"
										value="${assignBook.userName}" readonly> <label>Member
										Name</label>

								</div>

							</div>

							<div class="col-md-6">

								<div class="form-floating">

									<input type="text" class="form-control"
										value="${assignBook.userEmail}" readonly> <label>Email</label>

								</div>

							</div>

						</div>

						<div class="row">

							<div class="col-md-6">

								<div class="form-floating">

									<input type="text" class="form-control"
										value="${assignBook.issueDate}" readonly> <label>Issue
										Date</label>

								</div>

							</div>

							<div class="col-md-6">

								<div class="form-floating">

									<input type="text" class="form-control"
										value="${assignBook.dueDate}" readonly> <label>Due
										Date</label>

								</div>

							</div>

						</div>

						<div class="alert alert-warning mt-4">

							<h5>
								<i class="bi bi-exclamation-triangle-fill me-2"></i> Confirm
								Return
							</h5>

							<p class="mb-0">Click the button below to return this book.
								The system will automatically:</p>

							<ul class="mt-2">

								<li>Mark the issue record as <strong>RETURNED</strong></li>

								<li>Store the current return date.</li>

								<li>Increase the available copies by one.</li>

							</ul>

						</div>

						<div class="form-actions">

							<button type="submit" class="btn-modern">

								<i class="bi bi-arrow-return-left"></i> Return Book

							</button>

							<a
								href="${pageContext.request.contextPath}/AssignBookController?action=issuedBookList"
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