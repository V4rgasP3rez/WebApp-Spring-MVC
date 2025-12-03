<%@page import="java.util.Date"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>Spring MVC</title>
	 <!-- Bootstrap icons-->
     <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.5.0/font/bootstrap-icons.css" rel="stylesheet" type="text/css" />
     <!-- Google fonts-->
     <link href="https://fonts.googleapis.com/css?family=Lato:300,400,700,300italic,400italic,700italic" rel="stylesheet" type="text/css" />
     <!-- Core theme CSS (includes Bootstrap)-->
     <link href="<c:url value='/static/css/styles.css' />" rel="stylesheet" />
</head>
   <body>
       <!-- Navigation-->
       <nav class="navbar navbar-light bg-light static-top">
           <div class="container">
			<h5>Juan Pablo Vargas Pérez</h5>
           </div>
       </nav>
       <!-- Masthead-->
       <header class="masthead">
           <div class="container position-relative">
               <div class="row justify-content-center">
                   <div class="col-xl-6">
                       <div class="text-center text-white">
                           <!-- Page heading-->
                           <h1 class="mb-5">Curso de Spring MVC</h1> <br /> 
                           <h3>Inicio de Sesión</h3>
                           <div class="text-center text-danger mb-3">
								<font color="red">${errorMessage}</font></div>
                           <form class="form-subscribe" id="login" 
								action="/WebApp-Spring-MVC/login" method="POST">
                               <div class="row">
                                   <div class="col">
                                       <input class="form-control form-control-lg" name="email" 
                                       		id="emailAddress" type="email" placeholder="Email Address" 
                                       		data-sb-validations="required,email" /><br /><br />
									
                                       <input class="form-control form-control-lg" name="valid" 
                                       		id="valid" type="password" placeholder="Password" 
                                       		data-sb-validations="required,validate" /><br /><br />
									
									   <button class="btn btn-primary" id="submitButton" type="submit">Submit</button>
                                   </div>
                               </div>
                           </form>
                       </div>
                   </div>
               </div>
           </div>
       </header>
      
       <!-- Icons Grid-->

       <!-- Image Showcases-->

       <!-- Testimonials-->

       <!-- Call to Action-->

       <!-- Footer-->
       <footer class="footer bg-light">
           <div class="container">
               <div class="row">
                   <div class="col-lg-6 h-100 text-center text-lg-start my-auto">
                       <ul class="list-inline mb-2">
                           <li class="list-inline-item"><a href="#!">About</a></li>
                           <li class="list-inline-item">⋅</li>
                           <li class="list-inline-item"><a href="#!">Contact</a></li>
                           <li class="list-inline-item">⋅</li>
                           <li class="list-inline-item"><a href="#!">Terms of Use</a></li>
                           <li class="list-inline-item">⋅</li>
                           <li class="list-inline-item"><a href="#!">Privacy Policy</a></li>
                       </ul>
                       <p class="text-muted small mb-4 mb-lg-0">Developer Java FullStack</p>
                   </div>
                   <div class="col-lg-6 h-100 text-center text-lg-end my-auto">
                       <ul class="list-inline mb-0">
                           <li class="list-inline-item me-4">
                               <a href="#!"><i class="bi-facebook fs-3"></i></a>
                           </li>
                           <li class="list-inline-item me-4">
                               <a href="#!"><i class="bi-twitter fs-3"></i></a>
                           </li>
                           <li class="list-inline-item">
                               <a href="#!"><i class="bi-instagram fs-3"></i></a>
                           </li>
                       </ul>
                   </div>
               </div>
           </div>
       </footer>
       <!-- Bootstrap core JS-->
       <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"></script>
       <script src="https://cdn.startbootstrap.com/sb-forms-latest.js"></script>
   </body>
</html>