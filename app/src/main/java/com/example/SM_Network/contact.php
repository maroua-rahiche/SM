<?php
header("Content-Type: application/json");
header("Access-Control-Allow-Origin: *");

$conn = new mysqli("localhost", "root", "", "sm_network");

if ($conn->connect_error) {
    echo json_encode(["success" => false, "error" => "DB connection failed"]);
    exit;
}

$data = json_decode(file_get_contents("php://input"), true);

$name    = $conn->real_escape_string($data["name"] ?? "");
$email   = $conn->real_escape_string($data["email"] ?? "");
$message = $conn->real_escape_string($data["message"] ?? "");

if (empty($message)) {
    echo json_encode(["success" => false, "error" => "Message vide"]);
    exit;
}

$sql = "INSERT INTO messages (name, email, message) VALUES ('$name', '$email', '$message')";

if ($conn->query($sql)) {
    echo json_encode(["success" => true]);
} else {
    echo json_encode(["success" => false, "error" => $conn->error]);
}

$conn->close();
?>
