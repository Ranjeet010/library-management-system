<header class="navbar navbar-dark sticky-top flex-md-nowrap p-0 shadow">

	<a class="navbar-brand col-md-3 col-lg-2 me-0 px-3" href="#"> <i
		class="bi bi-book-half me-2"></i>Library
	</a>

	<button class="navbar-toggler position-absolute d-md-none collapsed"
		type="button" data-bs-toggle="collapse" data-bs-target="#sidebarMenu">

		<span class="navbar-toggler-icon"></span>

	</button>

	<div class="navbar-nav d-flex flex-row align-items-center me-3">

		<span class="text-white me-3"> Welcome, Admin </span>

		<div class="nav-item text-nowrap">
			<a class="nav-link px-3"
				href="${pageContext.request.contextPath}/AuthenticationController?action=logout">

				Sign Out </a>
		</div>

	</div>

</header>