<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="en">

<head>

<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Users - Library Management</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
<link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&family=Playfair+Display:wght@400;500;600&display=swap" rel="stylesheet">

<link rel="stylesheet"
      href="${pageContext.request.contextPath}/assets/css/common.css">

</head>

<body>

<%@ include file="includes/header.jsp"%>

<div class="container-fluid">

    <div class="row">

        <%@ include file="includes/sidebar.jsp"%>

        <main class="col-md-9 ms-sm-auto col-lg-10">

            <div class="page-header header-with-btn">

                <h1 class="h2">
                    <i class="bi bi-people-fill me-2"></i>
                    Users
                </h1>

                <a href="${pageContext.request.contextPath}/UserController?action=showAddUser"
                   class="btn-modern">

                    <i class="bi bi-person-plus"></i>

                    Add User

                </a>

            </div>

            <!-- Success Message -->

            <c:if test="${not empty successMessage}">

                <div class="alert alert-success alert-dismissible fade show">

                    ${successMessage}

                    <button type="button"
                            class="btn-close"
                            data-bs-dismiss="alert">
                    </button>

                </div>

            </c:if>

            <!-- Error Message -->

            <c:if test="${not empty errorMessage}">

                <div class="alert alert-danger alert-dismissible fade show">

                    ${errorMessage}

                    <button type="button"
                            class="btn-close"
                            data-bs-dismiss="alert">
                    </button>

                </div>

            </c:if>

            <div class="table-container">

                <div class="table-responsive">
                
          <c:choose>

    <c:when test="${not empty userList}">

        <table class="table table-hover align-middle">

            <thead>

                <tr>

                    <th>#</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Phone</th>
                    <th>Role</th>
                    <th>Address</th>
                    <th>Action</th>

                </tr>

            </thead>

            <tbody>

                <c:forEach var="user"
                           items="${userList}"
                           varStatus="status">

                    <tr>

                        <td>

                            <span class="badge bg-primary">

                                ${status.count}

                            </span>

                        </td>

                        <td>

                            <strong>

                                ${user.firstName}
                                ${user.lastName}

                            </strong>

                        </td>

                        <td>

                            ${user.email}

                        </td>

                        <td>

                            ${user.phoneNo}

                        </td>

                        <td>

                            <span class="badge bg-success">

                                ${user.role}

                            </span>

                        </td>

                        <td>

                            ${user.address}

                        </td>

                        <td>

                            <a href="${pageContext.request.contextPath}/UserController?action=viewUser&userId=${user.userId}"
                               class="btn btn-sm btn-outline-primary">

                                <i class="bi bi-pencil-square"></i>

                                Edit

                            </a>

                            <a href="${pageContext.request.contextPath}/UserController?action=deleteUser&userId=${user.userId}"
                               class="btn btn-sm btn-outline-danger"
                               onclick="return confirm('Are you sure you want to delete this user?');">

                                <i class="bi bi-trash"></i>

                                Delete

                            </a>

                        </td>

                    </tr>

                </c:forEach>

            </tbody>

        </table>

    </c:when>

    <c:otherwise>

        <div class="text-center p-5">

            <i class="bi bi-people fs-1 text-muted"></i>

            <h4 class="mt-3">

                No Users Found

            </h4>

            <p class="text-muted">

                No users are available in the system.

            </p>

        </div>

    </c:otherwise>

</c:choose>      

                </div>

            </div>

        </main>

    </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>

</html>
                