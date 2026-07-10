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

					<div>

						<h1 class="h2">

							<i class="bi bi-arrow-left-circle me-2"></i> Return Issued Books

						</h1>

						<p class="text-muted mb-0">Monitor borrowed books and record
							their safe return.</p>

					</div>

				</div>

				<!-- Success Message -->

				<c:if test="${not empty SuccessMessage}">

					<div class="alert alert-success alert-dismissible fade show">

						${SuccessMessage}

						<button type="button" class="btn-close" data-bs-dismiss="alert">
						</button>

					</div>

				</c:if>

				<!-- Error Message -->

				<c:if test="${not empty errorMessage}">

					<div class="alert alert-danger alert-dismissible fade show">

						${errorMessage}

						<button type="button" class="btn-close" data-bs-dismiss="alert">
						</button>

					</div>

				</c:if>

				<div class="table-container">

					<div class="table-responsive">

						<c:choose>

							<c:when test="${not empty issuedBookList}">

								<table class="table table-hover align-middle">

									<thead>

										<tr>

											<th>#</th>
											<th>Book</th>
											<th>Member</th>
											<th>Issued On</th>
											<th>Due Date</th>
											<th>Status</th>
											<th>Action</th>

										</tr>

									</thead>

									<tbody>

										<c:forEach var="issue" items="${issuedBookList}"
											varStatus="status">
											<tr>

												<td><span class="badge bg-primary">
														${status.count} </span></td>

												<td><strong>${issue.bookTitle}</strong>

													<div class="text-muted small">

														ISBN :
														<code>${issue.isbn}</code>

													</div></td>

												<td>

													<div>${issue.userName}</div>

													<div class="text-muted small">${issue.userEmail}</div>

												</td>

												<td>${issue.issueDate}</td>

												<td>${issue.dueDate}</td>

												<td><c:choose>

														<c:when test="${issue.status == 'ISSUED'}">

															<span class="badge bg-primary"> ISSUED </span>

														</c:when>

														<c:when test="${issue.status == 'RETURNED'}">

															<span class="badge bg-success"> RETURNED </span>

														</c:when>

														<c:otherwise>

															<span class="badge bg-secondary"> ${issue.status}

															</span>

														</c:otherwise>

													</c:choose></td>

												<td><a
													href="${pageContext.request.contextPath}/AssignBookController?action=showReturnBook&issueId=${issue.issueId}"
													class="btn btn-sm btn-outline-primary"> <i
														class="bi bi-arrow-return-left me-1"></i> Return

												</a></td>

											</tr>

										</c:forEach>

									</tbody>

								</table>



							</c:when>

							<c:otherwise>

								<div class="text-center p-5">

									<i class="bi bi-book fs-1 text-muted"></i>

									<h4 class="mt-3">No Issued Books Found</h4>

									<p class="text-muted">There are currently no books issued
										to any users.</p>

								</div>

							</c:otherwise>

						</c:choose>

					</div>

				</div>

			</main>

		</div>

	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>

</html>
