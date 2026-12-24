import Image from "next/image"
import Link from "next/link"
import "./Logo.css"

const Logo = () => {
  return (
    <div className="logo">
      <Link href="/">
        <Image src="/icons/icon_logo.svg" width={65} height={45} alt="아이티두 주식회사 로고 이미지" />
      </Link>
    </div>
  )
}
export default Logo