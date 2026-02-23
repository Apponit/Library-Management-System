<%--
  Created by IntelliJ IDEA.
  User: 26335
  Date: 2023/12/4
  Time: 15:10
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>

<head>

    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">


    <title>借阅记录</title>
    <meta name="keywords" content="图书管理后台主题,后台bootstrap框架,会员中心主题,后台HTML,响应式后台">
    <meta name="description" content="图书管理是一个完全响应式，基于Bootstrap3最新版本开发的扁平化主题，她采用了主流的左右两栏式布局，使用了Html5+CSS3等现代技术">

    <link rel="shortcut icon" href="favicon.ico">
    <link href="/css/bootstrap.min.css?v=3.3.7" rel="stylesheet">
    <link href="/css/font-awesome.css?v=4.4.0" rel="stylesheet">
    <link href="/css/plugins/iCheck/custom.css" rel="stylesheet">
    <link href="/css/animate.css" rel="stylesheet">
    <link href="/css/style.css?v=4.1.0" rel="stylesheet">
    <!-- Sweet Alert -->
    <link href="/css/plugins/sweetalert/sweetalert.css" rel="stylesheet">
    <!-- Data Tables -->
    <link href="/css/plugins/dataTables/dataTables.bootstrap.css" rel="stylesheet">


</head>

<body class="gray-bg">


<div class="modal inmodal" id="myModal" tabindex="-1" role="dialog" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content animated bounceInRight">
            <div class="modal-header">
                <button type="button" class="close" data-dismiss="modal"><span aria-hidden="true">&times;</span><span class="sr-only">关闭</span>
                </button>
<%--                <i class="fa fa-laptop modal-icon"></i>--%>
                <h4 class="modal-title">图书续借</h4>

                <div class="widget red-bg p-lg text-center">
                    <div class="m-b-md">
                        <i class="fa fa-bell fa-4x"></i>
                        <h1 class="m-xs">47</h1>
                        <h4 class="font-bold no-margins">
                            通知
                        </h4>
                        <h3>图书最多可续借10天，请在10天内归还！！！</h3>
                    </div>
                </div>


            </div>

<%--            <div class="modal-body">--%>
<%--                <div class="form-group">--%>
<%--                    <label>借书卡</label>--%>
<%--                    &lt;%&ndash;                    <input type="email" placeholder="请输入您的Email" class="form-control"></div>&ndash;%&gt;--%>
<%--                    <select class="form-control m-b" id="borrowCard" name="borrowCard">--%>

<%--                    </select>--%>
<%--                    <input type="hidden" id="bookId" name="bookId">--%>
<%--                </div>--%>





                <div class="modal-footer">
                    <button type="button" class="btn btn-white" data-dismiss="modal">关闭</button>
<%--                    <button type="button" class="btn btn-primary" onclick="submitData()">保存</button>--%>
                </div>
            </div>
        </div>
    </div>

</div>





<div class="wrapper wrapper-content animated fadeInRight">

    <div class="row">
        <div class="col-sm-12">
            <div class="ibox float-e-margins">
                <div class="ibox-title">
                    <h5>借阅记录管理</h5>
                    <div class="ibox-tools">
                        <a class="collapse-link">
                            <i class="fa fa-chevron-up"></i>
                        </a>
                        <a class="dropdown-toggle" data-toggle="dropdown" href="table_basic.html#">
                            <i class="fa fa-wrench"></i>
                        </a>
                        <ul class="dropdown-menu dropdown-user">
                            <li><a href="table_basic.html#">选项1</a>
                            </li>
                            <li><a href="table_basic.html#">选项2</a>
                            </li>
                        </ul>
                        <a class="close-link">
                            <i class="fa fa-times"></i>
                        </a>
                    </div>
                </div>
                <div class="ibox-content">
                    <div class="row">
                        <div class="col-sm-9 m-b-xs">
<%--                            <c:if test="${sessionScope.loginUser.isAdmin}">--%>
<%--                                <a href="/book/borrowCardServlet?action=saveOrUpdatePage" class="btn btn-success" type="button">--%>
<%--                                    <i class="fa fa-plus"></i>&nbsp;添加</a>--%>
<%--                            </c:if>--%>
                        </div>

                        <div class="col-sm-3">
                            <form action="/book/borrowRecoderServlet" id="myForm" method="get">
                                <div class="input-group">

                                        <input type="text" name="key" value="${pageUtils.key}" placeholder="请输入关键词" class="input-sm form-control">
                                        <span class="input-group-btn">
                                            <button type="submit" class="btn btn-sm btn-primary"> 搜索</button>
                                        <input type="hidden" name="action" value="list">
                                        <input type="hidden" id="pageNum" name="pageNum" value="${pageUtils.pageNum}">
                                        <input type="hidden" id="pageSize" name="pageSize" value="${pageUtils.pageSize}">
                                        </span>
                                </div>
                            </form>
                        </div>
                    </div>
                    <div class="table-responsive">
                        <table class="table table-striped">
                            <thead>
                            <tr>
                                <th></th>
                                <th>学生姓名</th>
                                <th>借书卡编号</th>
                                <th>书籍名称</th>
                                <th>图片</th>
                                <th>开始时间</th>
                                <th>归还时间</th>
                                <th>操作</th>
                            </tr>
                            </thead>
                            <tbody>
                            <c:forEach items="${requestScope.pageUtils.list}" var="entity">
                                <tr>
                                    <td>
                                        <input type="checkbox" class="i-checks" name="input[]">
                                    </td>
                                    <td>${entity.stuname}</td>
                                    <td>${entity.cardid}</td>
                                    <td>${entity.bookname}</td>
                                    <td><img src="/sys/downloadServlet?fileName=${entity.img}" style="width:60px;height:60px;"></td>
                                    <td>${entity.starttime}</td>
                                    <td>${entity.endtime}</td>
                                    <td>
                                        <c:if test="${!sessionScope.loginUser.isAdmin && entity.endtime==null}">

                                                <button class="btn btn-warning " onclick="backBook(${entity.id})"
                                                        type="button">
                                                    <i class="fa fa-backward"></i>&nbsp;归还
                                                </button>

                                                <button class="btn btn-info "
                                                        type="button"
                                                        id="myDialog" onclick="tBook(${entity.id})"  data-target="#myModal">
                                                    <i class="fa fa-paste"></i> 续借
                                                </button>
                                        </c:if>
                                    </td>
                                </tr>
                            </c:forEach>
                            </tbody>
                        </table>
                    </div>

                    <%@include file="/common/commonPage.jsp"%>

                </div>
            </div>
        </div>

    </div>
</div>

<!-- 全局js -->
<script src="/js/jquery.min.js?v=2.1.4"></script>
<script src="/js/bootstrap.min.js?v=3.3.7"></script>


<!-- Peity -->
<script src="/js/plugins/peity/jquery.peity.min.js"></script>

<!-- 自定义js -->
<script src="/js/content.js?v=1.0.0"></script>


<!-- iCheck -->
<script src="/js/plugins/iCheck/icheck.min.js"></script>

<!-- Peity -->
<script src="/js/demo/peity-demo.js"></script>

<!-- Sweet alert -->
<script src="/js/plugins/sweetalert/sweetalert.min.js"></script>

<script>
    $(document).ready(function () {
        $('.i-checks').iCheck({
            checkboxClass: 'icheckbox_square-green',
            radioClass: 'iradio_square-green',
        });
    });

    function backBook(id) {
        swal({
                title: "您确定要归还该书籍吗",
                text: "归还后将无法恢复，请谨慎操作！",
                type: "warning",
                showCancelButton: true,
                confirmButtonColor: "#DD6B55",
                confirmButtonText: "是的，我要归还！",
                cancelButtonText: "让我再考虑一下…",
                closeOnConfirm: false,
                closeOnCancel: false
            },
            function (isConfirm) {
                //window.location.href="/sys/"
                if (isConfirm) {
                    $.get("/book/borrowRecoderServlet?action=backBook&id=" + id, function (msg) {
                        swal("归还成功！", "您已经归还了该书籍！", "success");
                        //再发起一个查询操作
                        window.location.href = "/book/borrowRecoderServlet?action=list"
                    })
                } else {
                    swal("已取消", "您取消了删除操作！", "error");
                    window.location.href = "/book/borrowRecoderServlet?action=list"
                }
            });
    }


    function tBook(){
        $('#myModal').modal("show");
    }


</script>


<!--统计代码，可删除-->

</body>

</html>
